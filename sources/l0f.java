// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class l0f {
    public static volatile l0f a;
    public static volatile l0f b;
    public static final l0f c;

    static {
        l0f l0fVar = new l0f();
        Map map = Collections.EMPTY_MAP;
        c = l0fVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (l0f.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
