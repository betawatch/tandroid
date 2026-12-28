// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mb4 {
    public static volatile mb4 a;
    public static final mb4 b;

    static {
        mb4 mb4Var = new mb4();
        Map map = Collections.EMPTY_MAP;
        b = mb4Var;
    }

    public static mb4 a() {
        mb4 mb4Var;
        f59 f59Var = f59.c;
        mb4 mb4Var2 = a;
        if (mb4Var2 != null) {
            return mb4Var2;
        }
        synchronized (mb4.class) {
            mb4Var = a;
            if (mb4Var == null) {
                Class cls = lb4.a;
                mb4 mb4Var3 = null;
                if (cls != null) {
                    try {
                        mb4Var3 = (mb4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                mb4Var = mb4Var3 != null ? mb4Var3 : b;
                a = mb4Var;
            }
        }
        return mb4Var;
    }
}
