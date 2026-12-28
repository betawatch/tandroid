// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface di3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
