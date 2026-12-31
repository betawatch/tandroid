// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class op8 extends mx4 {
    private static final op8 DEFAULT_INSTANCE;
    private static volatile j48 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private fv5 strings_ = r19.d;

    static {
        op8 op8Var = new op8();
        DEFAULT_INSTANCE = op8Var;
        mx4.j(op8.class, op8Var);
    }

    public static op8 m() {
        return DEFAULT_INSTANCE;
    }

    public static np8 o() {
        return (np8) ((kx4) DEFAULT_INSTANCE.c(5));
    }

    @Override // mx4
    public final Object c(int i) {
        j48 j48Var;
        switch (qp8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new v79(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new op8();
            case 4:
                return new np8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                j48 j48Var2 = PARSER;
                if (j48Var2 != null) {
                    return j48Var2;
                }
                synchronized (op8.class) {
                    j48Var = PARSER;
                    if (j48Var == null) {
                        j48Var = new lx4();
                        PARSER = j48Var;
                    }
                }
                return j48Var;
            default:
                scg.a();
                return null;
        }
    }

    public final void l(Set set) {
        fv5 fv5Var = this.strings_;
        boolean z = ((u3) fv5Var).a;
        fv5 fv5Var2 = fv5Var;
        if (!z) {
            int size = fv5Var.size();
            r19 h = ((r19) fv5Var).h(size == 0 ? 10 : size << 1);
            this.strings_ = h;
            fv5Var2 = h;
        }
        Charset charset = gv5.a;
        if (fv5Var2 instanceof ArrayList) {
            ((ArrayList) fv5Var2).ensureCapacity(set.size() + fv5Var2.size());
        }
        int size2 = fv5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (fv5Var2.size() - size2) + " is null.";
                for (int size3 = fv5Var2.size() - 1; size3 >= size2; size3--) {
                    fv5Var2.remove(size3);
                }
                scg.i(str);
                return;
            }
            fv5Var2.add(obj);
        }
    }

    public final fv5 n() {
        return this.strings_;
    }
}
