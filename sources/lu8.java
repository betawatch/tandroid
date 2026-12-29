// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lu8 extends c05 {
    private static final lu8 DEFAULT_INSTANCE;
    private static volatile t88 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private py5 strings_ = z69.d;

    static {
        lu8 lu8Var = new lu8();
        DEFAULT_INSTANCE = lu8Var;
        c05.j(lu8.class, lu8Var);
    }

    public static lu8 m() {
        return DEFAULT_INSTANCE;
    }

    public static ku8 o() {
        return (ku8) ((a05) DEFAULT_INSTANCE.c(5));
    }

    @Override // c05
    public final Object c(int i) {
        t88 t88Var;
        switch (nu8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new dd9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new lu8();
            case 4:
                return new ku8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                t88 t88Var2 = PARSER;
                if (t88Var2 != null) {
                    return t88Var2;
                }
                synchronized (lu8.class) {
                    t88Var = PARSER;
                    if (t88Var == null) {
                        t88Var = new b05();
                        PARSER = t88Var;
                    }
                }
                return t88Var;
            default:
                i3g.b();
                return null;
        }
    }

    public final void l(Set set) {
        py5 py5Var = this.strings_;
        boolean z = ((t3) py5Var).a;
        py5 py5Var2 = py5Var;
        if (!z) {
            int size = py5Var.size();
            z69 h = ((z69) py5Var).h(size == 0 ? 10 : size << 1);
            this.strings_ = h;
            py5Var2 = h;
        }
        Charset charset = qy5.a;
        if (py5Var2 instanceof ArrayList) {
            ((ArrayList) py5Var2).ensureCapacity(set.size() + py5Var2.size());
        }
        int size2 = py5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (py5Var2.size() - size2) + " is null.";
                for (int size3 = py5Var2.size() - 1; size3 >= size2; size3--) {
                    py5Var2.remove(size3);
                }
                i3g.j(str);
                return;
            }
            py5Var2.add(obj);
        }
    }

    public final py5 n() {
        return this.strings_;
    }
}
