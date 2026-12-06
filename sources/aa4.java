// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class aa4 {
    public static volatile aa4 a;
    public static final aa4 b;

    static {
        aa4 aa4Var = new aa4();
        Map map = Collections.EMPTY_MAP;
        b = aa4Var;
    }

    public static aa4 a() {
        aa4 aa4Var;
        o39 o39Var = o39.c;
        aa4 aa4Var2 = a;
        if (aa4Var2 != null) {
            return aa4Var2;
        }
        synchronized (aa4.class) {
            aa4Var = a;
            if (aa4Var == null) {
                Class cls = z94.a;
                aa4 aa4Var3 = null;
                if (cls != null) {
                    try {
                        aa4Var3 = (aa4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                aa4Var = aa4Var3 != null ? aa4Var3 : b;
                a = aa4Var;
            }
        }
        return aa4Var;
    }
}
