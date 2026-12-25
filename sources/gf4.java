// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gf4 {
    public static volatile gf4 a;
    public static final gf4 b;

    static {
        gf4 gf4Var = new gf4();
        Map map = Collections.EMPTY_MAP;
        b = gf4Var;
    }

    public static gf4 a() {
        gf4 gf4Var;
        gd9 gd9Var = gd9.c;
        gf4 gf4Var2 = a;
        if (gf4Var2 != null) {
            return gf4Var2;
        }
        synchronized (gf4.class) {
            gf4Var = a;
            if (gf4Var == null) {
                Class cls = ff4.a;
                gf4 gf4Var3 = null;
                if (cls != null) {
                    try {
                        gf4Var3 = (gf4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                gf4Var = gf4Var3 != null ? gf4Var3 : b;
                a = gf4Var;
            }
        }
        return gf4Var;
    }
}
