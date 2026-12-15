// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class at8 extends zy4 {
    private static final at8 DEFAULT_INSTANCE;
    private static volatile u68 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private xx5 strings_ = u59.d;

    static {
        at8 at8Var = new at8();
        DEFAULT_INSTANCE = at8Var;
        zy4.j(at8.class, at8Var);
    }

    public static at8 m() {
        return DEFAULT_INSTANCE;
    }

    public static zs8 o() {
        return (zs8) ((xy4) DEFAULT_INSTANCE.c(5));
    }

    @Override // zy4
    public final Object c(int i) {
        u68 u68Var;
        switch (ct8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new xb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new at8();
            case 4:
                return new zs8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                u68 u68Var2 = PARSER;
                if (u68Var2 != null) {
                    return u68Var2;
                }
                synchronized (at8.class) {
                    u68Var = PARSER;
                    if (u68Var == null) {
                        u68Var = new yy4();
                        PARSER = u68Var;
                    }
                }
                return u68Var;
            default:
                xad.b();
                return null;
        }
    }

    public final void l(Set set) {
        xx5 xx5Var = this.strings_;
        boolean z = ((t3) xx5Var).a;
        xx5 xx5Var2 = xx5Var;
        if (!z) {
            int size = xx5Var.size();
            u59 j = ((u59) xx5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            xx5Var2 = j;
        }
        Charset charset = yx5.a;
        if (xx5Var2 instanceof ArrayList) {
            ((ArrayList) xx5Var2).ensureCapacity(set.size() + xx5Var2.size());
        }
        int size2 = xx5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (xx5Var2.size() - size2) + " is null.";
                for (int size3 = xx5Var2.size() - 1; size3 >= size2; size3--) {
                    xx5Var2.remove(size3);
                }
                xad.f(str);
                return;
            }
            xx5Var2.add(obj);
        }
    }

    public final xx5 n() {
        return this.strings_;
    }
}
