// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e19 extends c45 {
    private static final e19 DEFAULT_INSTANCE;
    private static volatile ve8 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private c46 strings_ = ee9.d;

    static {
        e19 e19Var = new e19();
        DEFAULT_INSTANCE = e19Var;
        c45.j(e19.class, e19Var);
    }

    public static e19 m() {
        return DEFAULT_INSTANCE;
    }

    public static d19 o() {
        return (d19) ((a45) DEFAULT_INSTANCE.c(5));
    }

    @Override // c45
    public final Object c(int i) {
        ve8 ve8Var;
        switch (g19.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new lk9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new e19();
            case 4:
                return new d19(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ve8 ve8Var2 = PARSER;
                if (ve8Var2 != null) {
                    return ve8Var2;
                }
                synchronized (e19.class) {
                    ve8Var = PARSER;
                    if (ve8Var == null) {
                        ve8Var = new b45();
                        PARSER = ve8Var;
                    }
                }
                return ve8Var;
            default:
                yaf.a();
                return null;
        }
    }

    public final void l(Set set) {
        c46 c46Var = this.strings_;
        boolean z = ((t3) c46Var).a;
        c46 c46Var2 = c46Var;
        if (!z) {
            int size = c46Var.size();
            ee9 h = ((ee9) c46Var).h(size == 0 ? 10 : size << 1);
            this.strings_ = h;
            c46Var2 = h;
        }
        Charset charset = d46.a;
        if (c46Var2 instanceof ArrayList) {
            ((ArrayList) c46Var2).ensureCapacity(set.size() + c46Var2.size());
        }
        int size2 = c46Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (c46Var2.size() - size2) + " is null.";
                for (int size3 = c46Var2.size() - 1; size3 >= size2; size3--) {
                    c46Var2.remove(size3);
                }
                yaf.i(str);
                return;
            }
            c46Var2.add(obj);
        }
    }

    public final c46 n() {
        return this.strings_;
    }
}
