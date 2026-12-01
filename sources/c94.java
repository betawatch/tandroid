// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class c94 {
    public static volatile c94 a;
    public static final c94 b;

    static {
        c94 c94Var = new c94();
        Map map = Collections.EMPTY_MAP;
        b = c94Var;
    }

    public static c94 a() {
        c94 c94Var;
        g19 g19Var = g19.c;
        c94 c94Var2 = a;
        if (c94Var2 != null) {
            return c94Var2;
        }
        synchronized (c94.class) {
            c94Var = a;
            if (c94Var == null) {
                Class cls = b94.a;
                c94 c94Var3 = null;
                if (cls != null) {
                    try {
                        c94Var3 = (c94) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                c94Var = c94Var3 != null ? c94Var3 : b;
                a = c94Var;
            }
        }
        return c94Var;
    }
}
