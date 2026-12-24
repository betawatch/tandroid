// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface hl3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
