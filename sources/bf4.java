// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bf4 {
    public static volatile bf4 a;
    public static final bf4 b;

    static {
        bf4 bf4Var = new bf4();
        Map map = Collections.EMPTY_MAP;
        b = bf4Var;
    }

    public static bf4 a() {
        bf4 bf4Var;
        ce9 ce9Var = ce9.c;
        bf4 bf4Var2 = a;
        if (bf4Var2 != null) {
            return bf4Var2;
        }
        synchronized (bf4.class) {
            bf4Var = a;
            if (bf4Var == null) {
                Class cls = af4.a;
                bf4 bf4Var3 = null;
                if (cls != null) {
                    try {
                        bf4Var3 = (bf4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                bf4Var = bf4Var3 != null ? bf4Var3 : b;
                a = bf4Var;
            }
        }
        return bf4Var;
    }
}
