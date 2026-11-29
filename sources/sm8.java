// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sm8 extends bw4 {
    private static final sm8 DEFAULT_INSTANCE;
    private static volatile p08 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private jt5 strings_ = ez8.d;

    static {
        sm8 sm8Var = new sm8();
        DEFAULT_INSTANCE = sm8Var;
        bw4.j(sm8.class, sm8Var);
    }

    public static sm8 m() {
        return DEFAULT_INSTANCE;
    }

    public static rm8 o() {
        return (rm8) ((zv4) DEFAULT_INSTANCE.c(5));
    }

    @Override // bw4
    public final Object c(int i) {
        p08 p08Var;
        switch (um8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new k59(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new sm8();
            case 4:
                return new rm8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                p08 p08Var2 = PARSER;
                if (p08Var2 != null) {
                    return p08Var2;
                }
                synchronized (sm8.class) {
                    p08Var = PARSER;
                    if (p08Var == null) {
                        p08Var = new aw4();
                        PARSER = p08Var;
                    }
                }
                return p08Var;
            default:
                w3d.b();
                return null;
        }
    }

    public final void l(Set set) {
        jt5 jt5Var = this.strings_;
        boolean z = ((t3) jt5Var).a;
        jt5 jt5Var2 = jt5Var;
        if (!z) {
            int size = jt5Var.size();
            ez8 j = ((ez8) jt5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            jt5Var2 = j;
        }
        Charset charset = kt5.a;
        if (jt5Var2 instanceof ArrayList) {
            ((ArrayList) jt5Var2).ensureCapacity(set.size() + jt5Var2.size());
        }
        int size2 = jt5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (jt5Var2.size() - size2) + " is null.";
                for (int size3 = jt5Var2.size() - 1; size3 >= size2; size3--) {
                    jt5Var2.remove(size3);
                }
                w3d.j(str);
                return;
            }
            jt5Var2.add(obj);
        }
    }

    public final jt5 n() {
        return this.strings_;
    }
}
