// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class g84 {
    public static volatile g84 a;
    public static final g84 b;

    static {
        g84 g84Var = new g84();
        Map map = Collections.EMPTY_MAP;
        b = g84Var;
    }

    public static g84 a() {
        g84 g84Var;
        d09 d09Var = d09.c;
        g84 g84Var2 = a;
        if (g84Var2 != null) {
            return g84Var2;
        }
        synchronized (g84.class) {
            g84Var = a;
            if (g84Var == null) {
                Class cls = f84.a;
                g84 g84Var3 = null;
                if (cls != null) {
                    try {
                        g84Var3 = (g84) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                g84Var = g84Var3 != null ? g84Var3 : b;
                a = g84Var;
            }
        }
        return g84Var;
    }
}
