package com.uploadportal.upload.bettingimages.services;

import com.uploadportal.upload.bettingimages.repositories.ImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ImageService {
    private final ImageRepository imageRepository;
}
