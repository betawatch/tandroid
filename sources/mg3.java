// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface mg3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
