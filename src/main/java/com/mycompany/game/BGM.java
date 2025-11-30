/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.game;

/**
 *
 * @author siras
 */
import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.io.InputStream;


/**
 *
 * @author uSeR
 */
public class BGM {
    Clip clip;
    AudioInputStream audioStream;
    InputStream audioSrc;
    String filePath;
   
    public BGM() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
            filePath = "C:\\BGM.wav";
            audioStream =  AudioSystem.getAudioInputStream(new File(filePath).getAbsoluteFile()); 
            clip = AudioSystem.getClip(); 
            clip.open(audioStream); 
            
        
        }
    public void play()  { 
        clip.loop(Clip.LOOP_CONTINUOUSLY);
        clip.start(); 
          
    } 
    public void stop() {
        clip.stop();
        clip.close();
    }
}