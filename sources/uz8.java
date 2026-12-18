// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uz8 extends d35 {
    private static final uz8 DEFAULT_INSTANCE;
    private static volatile ld8 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private d36 strings_ = pc9.d;

    static {
        uz8 uz8Var = new uz8();
        DEFAULT_INSTANCE = uz8Var;
        d35.j(uz8.class, uz8Var);
    }

    public static uz8 m() {
        return DEFAULT_INSTANCE;
    }

    public static tz8 o() {
        return (tz8) ((b35) DEFAULT_INSTANCE.c(5));
    }

    @Override // d35
    public final Object c(int i) {
        ld8 ld8Var;
        switch (wz8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new wi9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new uz8();
            case 4:
                return new tz8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ld8 ld8Var2 = PARSER;
                if (ld8Var2 != null) {
                    return ld8Var2;
                }
                synchronized (uz8.class) {
                    ld8Var = PARSER;
                    if (ld8Var == null) {
                        ld8Var = new c35();
                        PARSER = ld8Var;
                    }
                }
                return ld8Var;
            default:
                hpd.a();
                return null;
        }
    }

    public final void l(Set set) {
        d36 d36Var = this.strings_;
        boolean z = ((t3) d36Var).a;
        d36 d36Var2 = d36Var;
        if (!z) {
            int size = d36Var.size();
            pc9 j = ((pc9) d36Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            d36Var2 = j;
        }
        Charset charset = e36.a;
        if (d36Var2 instanceof ArrayList) {
            ((ArrayList) d36Var2).ensureCapacity(set.size() + d36Var2.size());
        }
        int size2 = d36Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (d36Var2.size() - size2) + " is null.";
                for (int size3 = d36Var2.size() - 1; size3 >= size2; size3--) {
                    d36Var2.remove(size3);
                }
                ild.c(str);
                return;
            }
            d36Var2.add(obj);
        }
    }

    public final d36 n() {
        return this.strings_;
    }
}
