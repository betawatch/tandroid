// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class af4 {
    public static volatile af4 a;
    public static final af4 b;

    static {
        af4 af4Var = new af4();
        Map map = Collections.EMPTY_MAP;
        b = af4Var;
    }

    public static af4 a() {
        af4 af4Var;
        cd9 cd9Var = cd9.c;
        af4 af4Var2 = a;
        if (af4Var2 != null) {
            return af4Var2;
        }
        synchronized (af4.class) {
            af4Var = a;
            if (af4Var == null) {
                Class cls = ze4.a;
                af4 af4Var3 = null;
                if (cls != null) {
                    try {
                        af4Var3 = (af4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                af4Var = af4Var3 != null ? af4Var3 : b;
                a = af4Var;
            }
        }
        return af4Var;
    }
}
