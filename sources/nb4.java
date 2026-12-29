// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nb4 {
    public static volatile nb4 a;
    public static final nb4 b;

    static {
        nb4 nb4Var = new nb4();
        Map map = Collections.EMPTY_MAP;
        b = nb4Var;
    }

    public static nb4 a() {
        nb4 nb4Var;
        x69 x69Var = x69.c;
        nb4 nb4Var2 = a;
        if (nb4Var2 != null) {
            return nb4Var2;
        }
        synchronized (nb4.class) {
            nb4Var = a;
            if (nb4Var == null) {
                Class cls = mb4.a;
                nb4 nb4Var3 = null;
                if (cls != null) {
                    try {
                        nb4Var3 = (nb4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                nb4Var = nb4Var3 != null ? nb4Var3 : b;
                a = nb4Var;
            }
        }
        return nb4Var;
    }
}
