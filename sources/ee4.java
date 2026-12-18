// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ee4 {
    public static volatile ee4 a;
    public static final ee4 b;

    static {
        ee4 ee4Var = new ee4();
        Map map = Collections.EMPTY_MAP;
        b = ee4Var;
    }

    public static ee4 a() {
        ee4 ee4Var;
        oc9 oc9Var = oc9.c;
        ee4 ee4Var2 = a;
        if (ee4Var2 != null) {
            return ee4Var2;
        }
        synchronized (ee4.class) {
            ee4Var = a;
            if (ee4Var == null) {
                Class cls = de4.a;
                ee4 ee4Var3 = null;
                if (cls != null) {
                    try {
                        ee4Var3 = (ee4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                ee4Var = ee4Var3 != null ? ee4Var3 : b;
                a = ee4Var;
            }
        }
        return ee4Var;
    }
}
