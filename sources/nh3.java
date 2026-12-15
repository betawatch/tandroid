// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface nh3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
