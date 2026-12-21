/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

import java.util.zip.ZipFile

new ZipFile(new File(basedir, 'target/multi-release-1.0.jar')).withCloseable { binary ->
    new ZipFile(new File(basedir, 'target/multi-release-1.0-sources.jar')).withCloseable { sources ->
        ['base': '', 'overlay': 'META-INF/versions/17/'].each { dir, prefix ->
            assert binary.getEntry(prefix + 'example/Version.class') != null
            def entry = sources.getEntry(prefix + 'example/Version.java')
            assert entry != null
            assert sources.getInputStream(entry).bytes == new File(basedir, "src/${dir}/example/Version.java").bytes
        }
        assert sources.getEntry('META-INF/versions/9/example/Version.java') == null
    }
}
