// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h19 extends h45 {
    private static final h19 DEFAULT_INSTANCE;
    private static volatile af8 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private k46 strings_ = he9.d;

    static {
        h19 h19Var = new h19();
        DEFAULT_INSTANCE = h19Var;
        h45.j(h19.class, h19Var);
    }

    public static h19 m() {
        return DEFAULT_INSTANCE;
    }

    public static g19 o() {
        return (g19) ((f45) DEFAULT_INSTANCE.c(5));
    }

    @Override // h45
    public final Object c(int i) {
        af8 af8Var;
        switch (j19.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new rk9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new h19();
            case 4:
                return new g19(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                af8 af8Var2 = PARSER;
                if (af8Var2 != null) {
                    return af8Var2;
                }
                synchronized (h19.class) {
                    af8Var = PARSER;
                    if (af8Var == null) {
                        af8Var = new g45();
                        PARSER = af8Var;
                    }
                }
                return af8Var;
            default:
                uod.b();
                return null;
        }
    }

    public final void l(Set set) {
        k46 k46Var = this.strings_;
        boolean z = ((t3) k46Var).a;
        k46 k46Var2 = k46Var;
        if (!z) {
            int size = k46Var.size();
            he9 h = ((he9) k46Var).h(size == 0 ? 10 : size << 1);
            this.strings_ = h;
            k46Var2 = h;
        }
        Charset charset = l46.a;
        if (k46Var2 instanceof ArrayList) {
            ((ArrayList) k46Var2).ensureCapacity(set.size() + k46Var2.size());
        }
        int size2 = k46Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (k46Var2.size() - size2) + " is null.";
                for (int size3 = k46Var2.size() - 1; size3 >= size2; size3--) {
                    k46Var2.remove(size3);
                }
                uod.j(str);
                return;
            }
            k46Var2.add(obj);
        }
    }

    public final k46 n() {
        return this.strings_;
    }
}
