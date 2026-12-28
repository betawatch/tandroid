// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ts8 extends b05 {
    private static final ts8 DEFAULT_INSTANCE;
    private static volatile b78 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private oy5 strings_ = h59.d;

    static {
        ts8 ts8Var = new ts8();
        DEFAULT_INSTANCE = ts8Var;
        b05.j(ts8.class, ts8Var);
    }

    public static ts8 m() {
        return DEFAULT_INSTANCE;
    }

    public static ss8 o() {
        return (ss8) ((zz4) DEFAULT_INSTANCE.c(5));
    }

    @Override // b05
    public final Object c(int i) {
        b78 b78Var;
        switch (vs8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new kb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new ts8();
            case 4:
                return new ss8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                b78 b78Var2 = PARSER;
                if (b78Var2 != null) {
                    return b78Var2;
                }
                synchronized (ts8.class) {
                    b78Var = PARSER;
                    if (b78Var == null) {
                        b78Var = new a05();
                        PARSER = b78Var;
                    }
                }
                return b78Var;
            default:
                i1g.a();
                return null;
        }
    }

    public final void l(Set set) {
        oy5 oy5Var = this.strings_;
        boolean z = ((t3) oy5Var).a;
        oy5 oy5Var2 = oy5Var;
        if (!z) {
            int size = oy5Var.size();
            h59 h = ((h59) oy5Var).h(size == 0 ? 10 : size << 1);
            this.strings_ = h;
            oy5Var2 = h;
        }
        Charset charset = py5.a;
        if (oy5Var2 instanceof ArrayList) {
            ((ArrayList) oy5Var2).ensureCapacity(set.size() + oy5Var2.size());
        }
        int size2 = oy5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (oy5Var2.size() - size2) + " is null.";
                for (int size3 = oy5Var2.size() - 1; size3 >= size2; size3--) {
                    oy5Var2.remove(size3);
                }
                i1g.h(str);
                return;
            }
            oy5Var2.add(obj);
        }
    }

    public final oy5 n() {
        return this.strings_;
    }
}
