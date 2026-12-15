// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ta4 {
    public static volatile ta4 a;
    public static final ta4 b;

    static {
        ta4 ta4Var = new ta4();
        Map map = Collections.EMPTY_MAP;
        b = ta4Var;
    }

    public static ta4 a() {
        ta4 ta4Var;
        t59 t59Var = t59.c;
        ta4 ta4Var2 = a;
        if (ta4Var2 != null) {
            return ta4Var2;
        }
        synchronized (ta4.class) {
            ta4Var = a;
            if (ta4Var == null) {
                Class cls = sa4.a;
                ta4 ta4Var3 = null;
                if (cls != null) {
                    try {
                        ta4Var3 = (ta4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                ta4Var = ta4Var3 != null ? ta4Var3 : b;
                a = ta4Var;
            }
        }
        return ta4Var;
    }
}
