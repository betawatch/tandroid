// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface kh3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
