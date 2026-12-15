// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface nh3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
