// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class im8 extends gv4 {
    private static final im8 DEFAULT_INSTANCE;
    private static volatile d08 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private os5 strings_ = vy8.d;

    static {
        im8 im8Var = new im8();
        DEFAULT_INSTANCE = im8Var;
        gv4.j(im8.class, im8Var);
    }

    public static im8 m() {
        return DEFAULT_INSTANCE;
    }

    public static hm8 o() {
        return (hm8) ((ev4) DEFAULT_INSTANCE.c(5));
    }

    @Override // gv4
    public final Object c(int i) {
        d08 d08Var;
        switch (km8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new d59(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new im8();
            case 4:
                return new hm8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                d08 d08Var2 = PARSER;
                if (d08Var2 != null) {
                    return d08Var2;
                }
                synchronized (im8.class) {
                    d08Var = PARSER;
                    if (d08Var == null) {
                        d08Var = new fv4();
                        PARSER = d08Var;
                    }
                }
                return d08Var;
            default:
                m6d.a();
                return null;
        }
    }

    public final void l(Set set) {
        os5 os5Var = this.strings_;
        boolean z = ((t3) os5Var).a;
        os5 os5Var2 = os5Var;
        if (!z) {
            int size = os5Var.size();
            vy8 j = ((vy8) os5Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            os5Var2 = j;
        }
        Charset charset = ps5.a;
        if (os5Var2 instanceof ArrayList) {
            ((ArrayList) os5Var2).ensureCapacity(set.size() + os5Var2.size());
        }
        int size2 = os5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (os5Var2.size() - size2) + " is null.";
                for (int size3 = os5Var2.size() - 1; size3 >= size2; size3--) {
                    os5Var2.remove(size3);
                }
                m6d.h(str);
                return;
            }
            os5Var2.add(obj);
        }
    }

    public final os5 n() {
        return this.strings_;
    }
}
