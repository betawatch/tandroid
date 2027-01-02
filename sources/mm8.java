// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mm8 extends sv4 {
    private static final mm8 DEFAULT_INSTANCE;
    private static volatile t18 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private zl6 preferences_ = zl6.b;

    static {
        mm8 mm8Var = new mm8();
        DEFAULT_INSTANCE = mm8Var;
        sv4.j(mm8.class, mm8Var);
    }

    public static km8 n() {
        return (km8) ((qv4) DEFAULT_INSTANCE.c(5));
    }

    public static mm8 o(FileInputStream fileInputStream) {
        mm8 mm8Var = DEFAULT_INSTANCE;
        gk2 gk2Var = new gk2(fileInputStream);
        u74 a = u74.a();
        sv4 i = mm8Var.i();
        try {
            hy8 hy8Var = hy8.c;
            hy8Var.getClass();
            yt9 a2 = hy8Var.a(i.getClass());
            ug0 ug0Var = gk2Var.b;
            if (ug0Var == null) {
                ug0Var = new ug0(gk2Var);
            }
            a2.i(i, ug0Var, a);
            a2.c(i);
            if (sv4.f(i, true)) {
                return (mm8) i;
            }
            throw new tt5(new dgf().getMessage());
        } catch (dgf e) {
            throw new tt5(e.getMessage());
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof tt5) {
                throw ((tt5) e2.getCause());
            }
            throw e2;
        } catch (tt5 e3) {
            if (e3.a) {
                throw new tt5(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof tt5) {
                throw ((tt5) e4.getCause());
            }
            throw new tt5(e4.getMessage(), e4);
        }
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
                return new h49(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", lm8.a});
            case 3:
                return new mm8();
            case 4:
                return new km8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                t18 t18Var2 = PARSER;
                if (t18Var2 != null) {
                    return t18Var2;
                }
                synchronized (mm8.class) {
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

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final zl6 m() {
        zl6 zl6Var = this.preferences_;
        if (zl6Var.a) {
            return zl6Var;
        }
        zl6 c = zl6Var.c();
        this.preferences_ = c;
        return c;
    }
}
