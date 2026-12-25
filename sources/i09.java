// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class i09 extends f45 {
    private static final i09 DEFAULT_INSTANCE;
    private static volatile ae8 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private h46 strings_ = id9.d;

    static {
        i09 i09Var = new i09();
        DEFAULT_INSTANCE = i09Var;
        f45.j(i09.class, i09Var);
    }

    public static i09 m() {
        return DEFAULT_INSTANCE;
    }

    public static h09 o() {
        return (h09) ((d45) DEFAULT_INSTANCE.c(5));
    }

    @Override // f45
    public final Object c(int i) {
        ae8 ae8Var;
        switch (k09.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new qj9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new i09();
            case 4:
                return new h09(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ae8 ae8Var2 = PARSER;
                if (ae8Var2 != null) {
                    return ae8Var2;
                }
                synchronized (i09.class) {
                    ae8Var = PARSER;
                    if (ae8Var == null) {
                        ae8Var = new e45();
                        PARSER = ae8Var;
                    }
                }
                return ae8Var;
            default:
                pod.b();
                return null;
        }
    }

    public final void l(Set set) {
        h46 h46Var = this.strings_;
        boolean z = ((t3) h46Var).a;
        h46 h46Var2 = h46Var;
        if (!z) {
            int size = h46Var.size();
            id9 h = ((id9) h46Var).h(size == 0 ? 10 : size << 1);
            this.strings_ = h;
            h46Var2 = h;
        }
        Charset charset = i46.a;
        if (h46Var2 instanceof ArrayList) {
            ((ArrayList) h46Var2).ensureCapacity(set.size() + h46Var2.size());
        }
        int size2 = h46Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (h46Var2.size() - size2) + " is null.";
                for (int size3 = h46Var2.size() - 1; size3 >= size2; size3--) {
                    h46Var2.remove(size3);
                }
                pod.j(str);
                return;
            }
            h46Var2.add(obj);
        }
    }

    public final h46 n() {
        return this.strings_;
    }
}
