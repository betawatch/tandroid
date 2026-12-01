// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class b94 {
    public static volatile b94 a;
    public static final b94 b;

    static {
        b94 b94Var = new b94();
        Map map = Collections.EMPTY_MAP;
        b = b94Var;
    }

    public static b94 a() {
        b94 b94Var;
        h19 h19Var = h19.c;
        b94 b94Var2 = a;
        if (b94Var2 != null) {
            return b94Var2;
        }
        synchronized (b94.class) {
            b94Var = a;
            if (b94Var == null) {
                Class cls = a94.a;
                b94 b94Var3 = null;
                if (cls != null) {
                    try {
                        b94Var3 = (b94) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                b94Var = b94Var3 != null ? b94Var3 : b;
                a = b94Var;
            }
        }
        return b94Var;
    }
}
