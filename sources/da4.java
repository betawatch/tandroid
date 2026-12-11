// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class da4 {
    public static volatile da4 a;
    public static final da4 b;

    static {
        da4 da4Var = new da4();
        Map map = Collections.EMPTY_MAP;
        b = da4Var;
    }

    public static da4 a() {
        da4 da4Var;
        o49 o49Var = o49.c;
        da4 da4Var2 = a;
        if (da4Var2 != null) {
            return da4Var2;
        }
        synchronized (da4.class) {
            da4Var = a;
            if (da4Var == null) {
                Class cls = ca4.a;
                da4 da4Var3 = null;
                if (cls != null) {
                    try {
                        da4Var3 = (da4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                da4Var = da4Var3 != null ? da4Var3 : b;
                a = da4Var;
            }
        }
        return da4Var;
    }
}
