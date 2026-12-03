// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class mp8 extends sx4 {
    private static final mp8 DEFAULT_INSTANCE;
    private static volatile f38 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private jv5 strings_ = z19.d;

    static {
        mp8 mp8Var = new mp8();
        DEFAULT_INSTANCE = mp8Var;
        sx4.j(mp8.class, mp8Var);
    }

    public static mp8 m() {
        return DEFAULT_INSTANCE;
    }

    public static lp8 o() {
        return (lp8) ((qx4) DEFAULT_INSTANCE.c(5));
    }

    @Override // sx4
    public final Object c(int i) {
        f38 f38Var;
        switch (op8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new f89(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new mp8();
            case 4:
                return new lp8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                f38 f38Var2 = PARSER;
                if (f38Var2 != null) {
                    return f38Var2;
                }
                synchronized (mp8.class) {
                    f38Var = PARSER;
                    if (f38Var == null) {
                        f38Var = new rx4();
                        PARSER = f38Var;
                    }
                }
                return f38Var;
            default:
                h7d.b();
                return null;
        }
    }

    public final void l(Set set) {
        jv5 jv5Var = this.strings_;
        boolean z = ((t3) jv5Var).a;
        jv5 jv5Var2 = jv5Var;
        if (!z) {
            int size = jv5Var.size();
            z19 j = ((z19) jv5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            jv5Var2 = j;
        }
        Charset charset = kv5.a;
        if (jv5Var2 instanceof ArrayList) {
            ((ArrayList) jv5Var2).ensureCapacity(set.size() + jv5Var2.size());
        }
        int size2 = jv5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (jv5Var2.size() - size2) + " is null.";
                for (int size3 = jv5Var2.size() - 1; size3 >= size2; size3--) {
                    jv5Var2.remove(size3);
                }
                h7d.j(str);
                return;
            }
            jv5Var2.add(obj);
        }
    }

    public final jv5 n() {
        return this.strings_;
    }
}
