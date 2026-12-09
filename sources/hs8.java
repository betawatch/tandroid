// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hs8 extends ly4 {
    private static final hs8 DEFAULT_INSTANCE;
    private static volatile b68 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private bx5 strings_ = a59.d;

    static {
        hs8 hs8Var = new hs8();
        DEFAULT_INSTANCE = hs8Var;
        ly4.j(hs8.class, hs8Var);
    }

    public static hs8 m() {
        return DEFAULT_INSTANCE;
    }

    public static gs8 o() {
        return (gs8) ((jy4) DEFAULT_INSTANCE.c(5));
    }

    @Override // ly4
    public final Object c(int i) {
        b68 b68Var;
        switch (js8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new cb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new hs8();
            case 4:
                return new gs8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                b68 b68Var2 = PARSER;
                if (b68Var2 != null) {
                    return b68Var2;
                }
                synchronized (hs8.class) {
                    b68Var = PARSER;
                    if (b68Var == null) {
                        b68Var = new ky4();
                        PARSER = b68Var;
                    }
                }
                return b68Var;
            default:
                c9d.b();
                return null;
        }
    }

    public final void l(Set set) {
        bx5 bx5Var = this.strings_;
        boolean z = ((t3) bx5Var).a;
        bx5 bx5Var2 = bx5Var;
        if (!z) {
            int size = bx5Var.size();
            a59 j = ((a59) bx5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            bx5Var2 = j;
        }
        Charset charset = cx5.a;
        if (bx5Var2 instanceof ArrayList) {
            ((ArrayList) bx5Var2).ensureCapacity(set.size() + bx5Var2.size());
        }
        int size2 = bx5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (bx5Var2.size() - size2) + " is null.";
                for (int size3 = bx5Var2.size() - 1; size3 >= size2; size3--) {
                    bx5Var2.remove(size3);
                }
                c9d.i(str);
                return;
            }
            bx5Var2.add(obj);
        }
    }

    public final bx5 n() {
        return this.strings_;
    }
}
