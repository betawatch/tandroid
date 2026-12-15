// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j0f {
    public static volatile j0f a;
    public static volatile j0f b;
    public static final j0f c;

    static {
        j0f j0fVar = new j0f();
        Map map = Collections.EMPTY_MAP;
        c = j0fVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (j0f.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
