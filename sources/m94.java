// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m94 {
    public static volatile m94 a;
    public static final m94 b;

    static {
        m94 m94Var = new m94();
        Map map = Collections.EMPTY_MAP;
        b = m94Var;
    }

    public static m94 a() {
        m94 m94Var;
        q19 q19Var = q19.c;
        m94 m94Var2 = a;
        if (m94Var2 != null) {
            return m94Var2;
        }
        synchronized (m94.class) {
            m94Var = a;
            if (m94Var == null) {
                Class cls = l94.a;
                m94 m94Var3 = null;
                if (cls != null) {
                    try {
                        m94Var3 = (m94) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                m94Var = m94Var3 != null ? m94Var3 : b;
                a = m94Var;
            }
        }
        return m94Var;
    }
}
