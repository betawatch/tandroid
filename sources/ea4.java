// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ea4 {
    public static volatile ea4 a;
    public static final ea4 b;

    static {
        ea4 ea4Var = new ea4();
        Map map = Collections.EMPTY_MAP;
        b = ea4Var;
    }

    public static ea4 a() {
        ea4 ea4Var;
        z49 z49Var = z49.c;
        ea4 ea4Var2 = a;
        if (ea4Var2 != null) {
            return ea4Var2;
        }
        synchronized (ea4.class) {
            ea4Var = a;
            if (ea4Var == null) {
                Class cls = da4.a;
                ea4 ea4Var3 = null;
                if (cls != null) {
                    try {
                        ea4Var3 = (ea4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                ea4Var = ea4Var3 != null ? ea4Var3 : b;
                a = ea4Var;
            }
        }
        return ea4Var;
    }
}
