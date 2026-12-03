// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mp8 extends tx4 {
    private static final mp8 DEFAULT_INSTANCE;
    private static volatile f38 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private kv5 strings_ = z19.d;

    static {
        mp8 mp8Var = new mp8();
        DEFAULT_INSTANCE = mp8Var;
        tx4.j(mp8.class, mp8Var);
    }

    public static mp8 m() {
        return DEFAULT_INSTANCE;
    }

    public static lp8 o() {
        return (lp8) ((rx4) DEFAULT_INSTANCE.c(5));
    }

    @Override // tx4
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
                        f38Var = new sx4();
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
        kv5 kv5Var = this.strings_;
        boolean z = ((t3) kv5Var).a;
        kv5 kv5Var2 = kv5Var;
        if (!z) {
            int size = kv5Var.size();
            z19 j = ((z19) kv5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            kv5Var2 = j;
        }
        Charset charset = lv5.a;
        if (kv5Var2 instanceof ArrayList) {
            ((ArrayList) kv5Var2).ensureCapacity(set.size() + kv5Var2.size());
        }
        int size2 = kv5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (kv5Var2.size() - size2) + " is null.";
                for (int size3 = kv5Var2.size() - 1; size3 >= size2; size3--) {
                    kv5Var2.remove(size3);
                }
                h7d.j(str);
                return;
            }
            kv5Var2.add(obj);
        }
    }

    public final kv5 n() {
        return this.strings_;
    }
}
