val lines = sc.textFile("Path/to/your/file")

val wordCount = lines.flatMap(_.split(" ")).map(w => (w, 1)).reduceByKey(_ + _)

wordCount.saveAsTextFile("Path/to/output")
