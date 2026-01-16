package de.samples.apicomparison.provider.boundary.graphql;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.tester.AutoConfigureHttpGraphQlTester;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.graphql.test.tester.HttpGraphQlTester;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureHttpGraphQlTester
@AutoConfigureTestDatabase
public class GraphQlApiTests {

    @Autowired
    HttpGraphQlTester graphQlTester;

    @Test
    void shouldCreateBlogPost() {
        graphQlTester
                .document("""
                    mutation {
                        createBlogPost(input: {
                            title: "Das ist ein toller Post",
                            content: "Das ist ein toller Content"
                        }) {
                            id
                        }
                    }
                """)
                .execute()
                .path("createBlogPost.id")
                .hasValue();
    }


}
