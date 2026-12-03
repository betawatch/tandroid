// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lp8 extends rx4 {
    private static final lp8 DEFAULT_INSTANCE;
    private static volatile e38 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private iv5 strings_ = y19.d;

    static {
        lp8 lp8Var = new lp8();
        DEFAULT_INSTANCE = lp8Var;
        rx4.j(lp8.class, lp8Var);
    }

    public static lp8 m() {
        return DEFAULT_INSTANCE;
    }

    public static kp8 o() {
        return (kp8) ((px4) DEFAULT_INSTANCE.c(5));
    }

    @Override // rx4
    public final Object c(int i) {
        e38 e38Var;
        switch (np8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new e89(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new lp8();
            case 4:
                return new kp8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e38 e38Var2 = PARSER;
                if (e38Var2 != null) {
                    return e38Var2;
                }
                synchronized (lp8.class) {
                    e38Var = PARSER;
                    if (e38Var == null) {
                        e38Var = new qx4();
                        PARSER = e38Var;
                    }
                }
                return e38Var;
            default:
                g7d.b();
                return null;
        }
    }

    public final void l(Set set) {
        iv5 iv5Var = this.strings_;
        boolean z = ((t3) iv5Var).a;
        iv5 iv5Var2 = iv5Var;
        if (!z) {
            int size = iv5Var.size();
            y19 j = ((y19) iv5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            iv5Var2 = j;
        }
        Charset charset = jv5.a;
        if (iv5Var2 instanceof ArrayList) {
            ((ArrayList) iv5Var2).ensureCapacity(set.size() + iv5Var2.size());
        }
        int size2 = iv5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (iv5Var2.size() - size2) + " is null.";
                for (int size3 = iv5Var2.size() - 1; size3 >= size2; size3--) {
                    iv5Var2.remove(size3);
                }
                g7d.j(str);
                return;
            }
            iv5Var2.add(obj);
        }
    }

    public final iv5 n() {
        return this.strings_;
    }
}
