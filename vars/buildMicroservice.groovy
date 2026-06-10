// vars/buildMicroservice.groovy

def call() {

    stage('Build') {
        sh 'mvn clean package'
    }

    stage('Test') {
        sh 'mvn test'
    }

    stage('Sonar') {
        sh 'mvn sonar:sonar'
    }

}