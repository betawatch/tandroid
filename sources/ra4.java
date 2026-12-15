// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ra4 {
    public static volatile ra4 a;
    public static final ra4 b;

    static {
        ra4 ra4Var = new ra4();
        Map map = Collections.EMPTY_MAP;
        b = ra4Var;
    }

    public static ra4 a() {
        ra4 ra4Var;
        q59 q59Var = q59.c;
        ra4 ra4Var2 = a;
        if (ra4Var2 != null) {
            return ra4Var2;
        }
        synchronized (ra4.class) {
            ra4Var = a;
            if (ra4Var == null) {
                Class cls = qa4.a;
                ra4 ra4Var3 = null;
                if (cls != null) {
                    try {
                        ra4Var3 = (ra4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                ra4Var = ra4Var3 != null ? ra4Var3 : b;
                a = ra4Var;
            }
        }
        return ra4Var;
    }
}
