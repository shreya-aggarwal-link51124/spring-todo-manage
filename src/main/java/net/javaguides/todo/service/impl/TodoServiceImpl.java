package net.javaguides.todo.service.impl;

import lombok.AllArgsConstructor;
import net.javaguides.todo.dto.TodoDto;
import net.javaguides.todo.entity.Todo;
import net.javaguides.todo.exception.ResourceNotFoundException;
import net.javaguides.todo.repository.TodoRepository;
import net.javaguides.todo.service.TodoService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class TodoServiceImpl implements TodoService {
    private TodoRepository todoRepository;
    private ModelMapper modelMapper;

    @Override
    public TodoDto addTodo(TodoDto todoDto) {
        //convert todo dto to todo object
        Todo todo=modelMapper.map(todoDto,Todo.class);


        //save the object
        Todo savedOb=todoRepository.save(todo);

        TodoDto todoDto1=modelMapper.map(savedOb,TodoDto.class);

        //return saved object dto
        return todoDto1;
    }

    @Override
    public TodoDto getTodoById(Long id) {
        Todo todo=todoRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("resource not found with id " + id));
        TodoDto todoDto=modelMapper.map(todo,TodoDto.class);
        return todoDto;
    }

    @Override
    public List<TodoDto> getAllTodos() {
        List<Todo> todos= todoRepository.findAll();
        return todos.stream().map((t)-> modelMapper.map(t,TodoDto.class)).collect(Collectors.toList());
    }

    @Override
    public TodoDto updateTodo(TodoDto todoDto, Long id) {
        Todo todo= todoRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("resource not found with id " + id));
        todo.setTitle(todoDto.getTitle());
        todo.setDescription(todoDto.getDescription());
        todo.setCompleted(todoDto.isCompleted());
        Todo updated=todoRepository.save(todo);
        return modelMapper.map(updated,TodoDto.class);
    }

    @Override
    public void deleteTodoById(Long id) {
        Todo todo= todoRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("resource not found with id " + id));
        todoRepository.delete(todo);
    }

    @Override
    public TodoDto completeTodoById(Long id) {
        Todo todo= todoRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("resource not found with id " + id));
        todo.setCompleted(true);
        return modelMapper.map( todoRepository.save(todo), TodoDto.class );
    }

    @Override
    public TodoDto incompleteTodoById(Long id) {
        Todo todo= todoRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("resource not found with id " + id));
        todo.setCompleted(false);
        return modelMapper.map( todoRepository.save(todo), TodoDto.class );
    }


}
