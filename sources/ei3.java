// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface ei3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
