// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rn8 extends bw4 {
    private static final rn8 DEFAULT_INSTANCE;
    private static volatile k18 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private rt5 strings_ = e09.d;

    static {
        rn8 rn8Var = new rn8();
        DEFAULT_INSTANCE = rn8Var;
        bw4.j(rn8.class, rn8Var);
    }

    public static rn8 m() {
        return DEFAULT_INSTANCE;
    }

    public static qn8 o() {
        return (qn8) ((zv4) DEFAULT_INSTANCE.c(5));
    }

    @Override // bw4
    public final Object c(int i) {
        k18 k18Var;
        switch (tn8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new j69(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new rn8();
            case 4:
                return new qn8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                k18 k18Var2 = PARSER;
                if (k18Var2 != null) {
                    return k18Var2;
                }
                synchronized (rn8.class) {
                    k18Var = PARSER;
                    if (k18Var == null) {
                        k18Var = new aw4();
                        PARSER = k18Var;
                    }
                }
                return k18Var;
            default:
                p4d.b();
                return null;
        }
    }

    public final void l(Set set) {
        rt5 rt5Var = this.strings_;
        boolean z = ((t3) rt5Var).a;
        rt5 rt5Var2 = rt5Var;
        if (!z) {
            int size = rt5Var.size();
            e09 j = ((e09) rt5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            rt5Var2 = j;
        }
        Charset charset = st5.a;
        if (rt5Var2 instanceof ArrayList) {
            ((ArrayList) rt5Var2).ensureCapacity(set.size() + rt5Var2.size());
        }
        int size2 = rt5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (rt5Var2.size() - size2) + " is null.";
                for (int size3 = rt5Var2.size() - 1; size3 >= size2; size3--) {
                    rt5Var2.remove(size3);
                }
                p4d.j(str);
                return;
            }
            rt5Var2.add(obj);
        }
    }

    public final rt5 n() {
        return this.strings_;
    }
}
