// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cr8 extends hy4 {
    private static final cr8 DEFAULT_INSTANCE;
    private static volatile t48 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private xv5 strings_ = p39.d;

    static {
        cr8 cr8Var = new cr8();
        DEFAULT_INSTANCE = cr8Var;
        hy4.j(cr8.class, cr8Var);
    }

    public static cr8 m() {
        return DEFAULT_INSTANCE;
    }

    public static br8 o() {
        return (br8) ((fy4) DEFAULT_INSTANCE.c(5));
    }

    @Override // hy4
    public final Object c(int i) {
        t48 t48Var;
        switch (er8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new x99(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new cr8();
            case 4:
                return new br8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                t48 t48Var2 = PARSER;
                if (t48Var2 != null) {
                    return t48Var2;
                }
                synchronized (cr8.class) {
                    t48Var = PARSER;
                    if (t48Var == null) {
                        t48Var = new gy4();
                        PARSER = t48Var;
                    }
                }
                return t48Var;
            default:
                i8d.b();
                return null;
        }
    }

    public final void l(Set set) {
        xv5 xv5Var = this.strings_;
        boolean z = ((t3) xv5Var).a;
        xv5 xv5Var2 = xv5Var;
        if (!z) {
            int size = xv5Var.size();
            p39 j = ((p39) xv5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            xv5Var2 = j;
        }
        Charset charset = yv5.a;
        if (xv5Var2 instanceof ArrayList) {
            ((ArrayList) xv5Var2).ensureCapacity(set.size() + xv5Var2.size());
        }
        int size2 = xv5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (xv5Var2.size() - size2) + " is null.";
                for (int size3 = xv5Var2.size() - 1; size3 >= size2; size3--) {
                    xv5Var2.remove(size3);
                }
                i8d.i(str);
                return;
            }
            xv5Var2.add(obj);
        }
    }

    public final xv5 n() {
        return this.strings_;
    }
}
