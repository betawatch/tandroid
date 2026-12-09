// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface ch3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
