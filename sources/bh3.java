// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface bh3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
