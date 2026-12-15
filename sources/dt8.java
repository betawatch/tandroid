// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dt8 extends cz4 {
    private static final dt8 DEFAULT_INSTANCE;
    private static volatile x68 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private ay5 strings_ = x59.d;

    static {
        dt8 dt8Var = new dt8();
        DEFAULT_INSTANCE = dt8Var;
        cz4.j(dt8.class, dt8Var);
    }

    public static dt8 m() {
        return DEFAULT_INSTANCE;
    }

    public static ct8 o() {
        return (ct8) ((az4) DEFAULT_INSTANCE.c(5));
    }

    @Override // cz4
    public final Object c(int i) {
        x68 x68Var;
        switch (ft8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new ac9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new dt8();
            case 4:
                return new ct8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                x68 x68Var2 = PARSER;
                if (x68Var2 != null) {
                    return x68Var2;
                }
                synchronized (dt8.class) {
                    x68Var = PARSER;
                    if (x68Var == null) {
                        x68Var = new bz4();
                        PARSER = x68Var;
                    }
                }
                return x68Var;
            default:
                bbd.b();
                return null;
        }
    }

    public final void l(Set set) {
        ay5 ay5Var = this.strings_;
        boolean z = ((t3) ay5Var).a;
        ay5 ay5Var2 = ay5Var;
        if (!z) {
            int size = ay5Var.size();
            x59 j = ((x59) ay5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            ay5Var2 = j;
        }
        Charset charset = by5.a;
        if (ay5Var2 instanceof ArrayList) {
            ((ArrayList) ay5Var2).ensureCapacity(set.size() + ay5Var2.size());
        }
        int size2 = ay5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (ay5Var2.size() - size2) + " is null.";
                for (int size3 = ay5Var2.size() - 1; size3 >= size2; size3--) {
                    ay5Var2.remove(size3);
                }
                bbd.f(str);
                return;
            }
            ay5Var2.add(obj);
        }
    }

    public final ay5 n() {
        return this.strings_;
    }
}
