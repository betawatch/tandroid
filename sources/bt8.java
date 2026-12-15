// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bt8 extends az4 {
    private static final bt8 DEFAULT_INSTANCE;
    private static volatile v68 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private yx5 strings_ = v59.d;

    static {
        bt8 bt8Var = new bt8();
        DEFAULT_INSTANCE = bt8Var;
        az4.j(bt8.class, bt8Var);
    }

    public static bt8 m() {
        return DEFAULT_INSTANCE;
    }

    public static at8 o() {
        return (at8) ((yy4) DEFAULT_INSTANCE.c(5));
    }

    @Override // az4
    public final Object c(int i) {
        v68 v68Var;
        switch (dt8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new yb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new bt8();
            case 4:
                return new at8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                v68 v68Var2 = PARSER;
                if (v68Var2 != null) {
                    return v68Var2;
                }
                synchronized (bt8.class) {
                    v68Var = PARSER;
                    if (v68Var == null) {
                        v68Var = new zy4();
                        PARSER = v68Var;
                    }
                }
                return v68Var;
            default:
                zad.b();
                return null;
        }
    }

    public final void l(Set set) {
        yx5 yx5Var = this.strings_;
        boolean z = ((t3) yx5Var).a;
        yx5 yx5Var2 = yx5Var;
        if (!z) {
            int size = yx5Var.size();
            v59 j = ((v59) yx5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            yx5Var2 = j;
        }
        Charset charset = zx5.a;
        if (yx5Var2 instanceof ArrayList) {
            ((ArrayList) yx5Var2).ensureCapacity(set.size() + yx5Var2.size());
        }
        int size2 = yx5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (yx5Var2.size() - size2) + " is null.";
                for (int size3 = yx5Var2.size() - 1; size3 >= size2; size3--) {
                    yx5Var2.remove(size3);
                }
                zad.f(str);
                return;
            }
            yx5Var2.add(obj);
        }
    }

    public final yx5 n() {
        return this.strings_;
    }
}
