def docker_creds(String DockerHubCreds )
{
withCredentials([usernamePassword(credentialsId: '${DockerHubcreds}', passwordVariable: 'password', usernameVariable: 'username')]) 
    {
        echo "====logging into docker hub===="
        sh "/usr/bin/docker login -u ${username} -p ${password}"
        sh "docker login -u ${username} -p ${password}"
        echo "==logged in successfully=="
    }
}    