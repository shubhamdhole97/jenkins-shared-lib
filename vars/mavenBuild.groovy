def call() {

    stage('Maven Clean') {
        sh 'mvn clean'
    }

    stage('Maven Build') {
        sh 'mvn package'
    }
}
