package com.example.learning_springboot.mapper;

import com.example.learning_springboot.dto.request.UserCreationRequest;
import com.example.learning_springboot.dto.request.UserUpdateRequest;
import com.example.learning_springboot.dto.response.UserResponse;
import com.example.learning_springboot.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);
    UserResponse toUserResponse(User user);
    void updateUser(@MappingTarget User user, UserUpdateRequest userUpdateRequest);
}
