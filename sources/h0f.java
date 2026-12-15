// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class h0f {
    public static volatile h0f a;
    public static volatile h0f b;
    public static final h0f c;

    static {
        h0f h0fVar = new h0f();
        Map map = Collections.EMPTY_MAP;
        c = h0fVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (h0f.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
