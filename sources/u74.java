// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u74 {
    public static volatile u74 a;
    public static final u74 b;

    static {
        u74 u74Var = new u74();
        Map map = Collections.EMPTY_MAP;
        b = u74Var;
    }

    public static u74 a() {
        u74 u74Var;
        hy8 hy8Var = hy8.c;
        u74 u74Var2 = a;
        if (u74Var2 != null) {
            return u74Var2;
        }
        synchronized (u74.class) {
            u74Var = a;
            if (u74Var == null) {
                Class cls = t74.a;
                u74 u74Var3 = null;
                if (cls != null) {
                    try {
                        u74Var3 = (u74) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                u74Var = u74Var3 != null ? u74Var3 : b;
                a = u74Var;
            }
        }
        return u74Var;
    }
}
