// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e09 extends b45 {
    private static final e09 DEFAULT_INSTANCE;
    private static volatile vd8 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private a46 strings_ = ed9.d;

    static {
        e09 e09Var = new e09();
        DEFAULT_INSTANCE = e09Var;
        b45.j(e09.class, e09Var);
    }

    public static e09 m() {
        return DEFAULT_INSTANCE;
    }

    public static d09 o() {
        return (d09) ((z35) DEFAULT_INSTANCE.c(5));
    }

    @Override // b45
    public final Object c(int i) {
        vd8 vd8Var;
        switch (g09.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new lj9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new e09();
            case 4:
                return new d09(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                vd8 vd8Var2 = PARSER;
                if (vd8Var2 != null) {
                    return vd8Var2;
                }
                synchronized (e09.class) {
                    vd8Var = PARSER;
                    if (vd8Var == null) {
                        vd8Var = new a45();
                        PARSER = vd8Var;
                    }
                }
                return vd8Var;
            default:
                j9f.a();
                return null;
        }
    }

    public final void l(Set set) {
        a46 a46Var = this.strings_;
        boolean z = ((t3) a46Var).a;
        a46 a46Var2 = a46Var;
        if (!z) {
            int size = a46Var.size();
            ed9 h = ((ed9) a46Var).h(size == 0 ? 10 : size << 1);
            this.strings_ = h;
            a46Var2 = h;
        }
        Charset charset = b46.a;
        if (a46Var2 instanceof ArrayList) {
            ((ArrayList) a46Var2).ensureCapacity(set.size() + a46Var2.size());
        }
        int size2 = a46Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (a46Var2.size() - size2) + " is null.";
                for (int size3 = a46Var2.size() - 1; size3 >= size2; size3--) {
                    a46Var2.remove(size3);
                }
                j9f.i(str);
                return;
            }
            a46Var2.add(obj);
        }
    }

    public final a46 n() {
        return this.strings_;
    }
}
