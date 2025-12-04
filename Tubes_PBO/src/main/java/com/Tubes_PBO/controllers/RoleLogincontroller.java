package com.Tubes_PBO.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;

public class RoleLogincontroller {

    @FXML
    private void onCustomerClick(ActionEvent event) {
        loadPage(event, "/fxml/Login.fxml");
    }

    @FXML
    private void onKaryawanClick(ActionEvent event) {
        loadPage(event, "/fxml/Login.fxml");
    }

    private void loadPage(ActionEvent event, String path) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(path));

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            System.out.println("⚠ ERROR: Tidak bisa load " + path);
            e.printStackTrace();
        }
    }
}
