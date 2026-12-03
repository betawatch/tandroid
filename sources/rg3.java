// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface rg3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
