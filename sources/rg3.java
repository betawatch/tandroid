// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface rg3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
