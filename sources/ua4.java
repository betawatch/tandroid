// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ua4 {
    public static volatile ua4 a;
    public static final ua4 b;

    static {
        ua4 ua4Var = new ua4();
        Map map = Collections.EMPTY_MAP;
        b = ua4Var;
    }

    public static ua4 a() {
        ua4 ua4Var;
        u59 u59Var = u59.c;
        ua4 ua4Var2 = a;
        if (ua4Var2 != null) {
            return ua4Var2;
        }
        synchronized (ua4.class) {
            ua4Var = a;
            if (ua4Var == null) {
                Class cls = ta4.a;
                ua4 ua4Var3 = null;
                if (cls != null) {
                    try {
                        ua4Var3 = (ua4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                ua4Var = ua4Var3 != null ? ua4Var3 : b;
                a = ua4Var;
            }
        }
        return ua4Var;
    }
}
