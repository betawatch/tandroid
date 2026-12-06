// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ar8 extends hy4 {
    private static final ar8 DEFAULT_INSTANCE;
    private static volatile t48 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private xo6 preferences_ = xo6.b;

    static {
        ar8 ar8Var = new ar8();
        DEFAULT_INSTANCE = ar8Var;
        hy4.j(ar8.class, ar8Var);
    }

    public static yq8 n() {
        return (yq8) ((fy4) DEFAULT_INSTANCE.c(5));
    }

    public static ar8 o(FileInputStream fileInputStream) {
        ar8 ar8Var = DEFAULT_INSTANCE;
        pm2 pm2Var = new pm2(fileInputStream);
        aa4 a = aa4.a();
        hy4 i = ar8Var.i();
        try {
            o39 o39Var = o39.c;
            o39Var.getClass();
            h1a a2 = o39Var.a(i.getClass());
            fg0 fg0Var = pm2Var.b;
            if (fg0Var == null) {
                fg0Var = new fg0(pm2Var);
            }
            a2.i(i, fg0Var, a);
            a2.c(i);
            if (hy4.f(i, true)) {
                return (ar8) i;
            }
            throw new kw5(new bhc().getMessage());
        } catch (bhc e) {
            throw new kw5(e.getMessage());
        } catch (kw5 e2) {
            if (e2.a) {
                throw new kw5(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof kw5) {
                throw ((kw5) e3.getCause());
            }
            throw new kw5(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof kw5) {
                throw ((kw5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // hy4
    public final Object c(int i) {
        t48 t48Var;
        switch (er8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new x99(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", zq8.a});
            case 3:
                return new ar8();
            case 4:
                return new yq8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                t48 t48Var2 = PARSER;
                if (t48Var2 != null) {
                    return t48Var2;
                }
                synchronized (ar8.class) {
                    t48Var = PARSER;
                    if (t48Var == null) {
                        t48Var = new gy4();
                        PARSER = t48Var;
                    }
                }
                return t48Var;
            default:
                i8d.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final xo6 m() {
        xo6 xo6Var = this.preferences_;
        if (xo6Var.a) {
            return xo6Var;
        }
        xo6 c = xo6Var.c();
        this.preferences_ = c;
        return c;
    }
}
