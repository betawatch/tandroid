// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface kh3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
