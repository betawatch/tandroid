// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class tu8 extends gz4 {
    private static final tu8 DEFAULT_INSTANCE;
    private static volatile o88 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private ly5 strings_ = r79.d;

    static {
        tu8 tu8Var = new tu8();
        DEFAULT_INSTANCE = tu8Var;
        gz4.j(tu8.class, tu8Var);
    }

    public static tu8 m() {
        return DEFAULT_INSTANCE;
    }

    public static su8 o() {
        return (su8) ((ez4) DEFAULT_INSTANCE.c(5));
    }

    @Override // gz4
    public final Object c(int i) {
        o88 o88Var;
        switch (vu8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new wd9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new tu8();
            case 4:
                return new su8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                o88 o88Var2 = PARSER;
                if (o88Var2 != null) {
                    return o88Var2;
                }
                synchronized (tu8.class) {
                    o88Var = PARSER;
                    if (o88Var == null) {
                        o88Var = new fz4();
                        PARSER = o88Var;
                    }
                }
                return o88Var;
            default:
                hed.b();
                return null;
        }
    }

    public final void l(Set set) {
        ly5 ly5Var = this.strings_;
        boolean z = ((t3) ly5Var).a;
        ly5 ly5Var2 = ly5Var;
        if (!z) {
            int size = ly5Var.size();
            r79 j = ((r79) ly5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            ly5Var2 = j;
        }
        Charset charset = my5.a;
        if (ly5Var2 instanceof ArrayList) {
            ((ArrayList) ly5Var2).ensureCapacity(set.size() + ly5Var2.size());
        }
        int size2 = ly5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (ly5Var2.size() - size2) + " is null.";
                for (int size3 = ly5Var2.size() - 1; size3 >= size2; size3--) {
                    ly5Var2.remove(size3);
                }
                hed.f(str);
                return;
            }
            ly5Var2.add(obj);
        }
    }

    public final ly5 n() {
        return this.strings_;
    }
}
