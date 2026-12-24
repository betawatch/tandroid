// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class t3f {
    public static volatile t3f a;
    public static volatile t3f b;
    public static final t3f c;

    static {
        t3f t3fVar = new t3f();
        Map map = Collections.EMPTY_MAP;
        c = t3fVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (t3f.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
