// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface rg3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
