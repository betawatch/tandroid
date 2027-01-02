// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class om8 extends sv4 {
    private static final om8 DEFAULT_INSTANCE;
    private static volatile t18 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private gt5 strings_ = iy8.d;

    static {
        om8 om8Var = new om8();
        DEFAULT_INSTANCE = om8Var;
        sv4.j(om8.class, om8Var);
    }

    public static om8 m() {
        return DEFAULT_INSTANCE;
    }

    public static nm8 o() {
        return (nm8) ((qv4) DEFAULT_INSTANCE.c(5));
    }

    @Override // sv4
    public final Object c(int i) {
        t18 t18Var;
        switch (qm8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new h49(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new om8();
            case 4:
                return new nm8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                t18 t18Var2 = PARSER;
                if (t18Var2 != null) {
                    return t18Var2;
                }
                synchronized (om8.class) {
                    t18Var = PARSER;
                    if (t18Var == null) {
                        t18Var = new rv4();
                        PARSER = t18Var;
                    }
                }
                return t18Var;
            default:
                tag.b();
                return null;
        }
    }

    public final void l(Set set) {
        gt5 gt5Var = this.strings_;
        boolean z = ((u3) gt5Var).a;
        gt5 gt5Var2 = gt5Var;
        if (!z) {
            int size = gt5Var.size();
            iy8 h = ((iy8) gt5Var).h(size == 0 ? 10 : size << 1);
            this.strings_ = h;
            gt5Var2 = h;
        }
        Charset charset = ht5.a;
        if (gt5Var2 instanceof ArrayList) {
            ((ArrayList) gt5Var2).ensureCapacity(set.size() + gt5Var2.size());
        }
        int size2 = gt5Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (gt5Var2.size() - size2) + " is null.";
                for (int size3 = gt5Var2.size() - 1; size3 >= size2; size3--) {
                    gt5Var2.remove(size3);
                }
                tag.j(str);
                return;
            }
            gt5Var2.add(obj);
        }
    }

    public final gt5 n() {
        return this.strings_;
    }
}
