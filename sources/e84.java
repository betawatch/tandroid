// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e84 {
    public static volatile e84 a;
    public static final e84 b;

    static {
        e84 e84Var = new e84();
        Map map = Collections.EMPTY_MAP;
        b = e84Var;
    }

    public static e84 a() {
        e84 e84Var;
        uy8 uy8Var = uy8.c;
        e84 e84Var2 = a;
        if (e84Var2 != null) {
            return e84Var2;
        }
        synchronized (e84.class) {
            e84Var = a;
            if (e84Var == null) {
                Class cls = d84.a;
                e84 e84Var3 = null;
                if (cls != null) {
                    try {
                        e84Var3 = (e84) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                e84Var = e84Var3 != null ? e84Var3 : b;
                a = e84Var;
            }
        }
        return e84Var;
    }
}
