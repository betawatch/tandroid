// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ju8 extends c05 {
    private static final ju8 DEFAULT_INSTANCE;
    private static volatile t88 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private xr6 preferences_ = xr6.b;

    static {
        ju8 ju8Var = new ju8();
        DEFAULT_INSTANCE = ju8Var;
        c05.j(ju8.class, ju8Var);
    }

    public static hu8 n() {
        return (hu8) ((a05) DEFAULT_INSTANCE.c(5));
    }

    public static ju8 o(FileInputStream fileInputStream) {
        ju8 ju8Var = DEFAULT_INSTANCE;
        pm2 pm2Var = new pm2(fileInputStream);
        nb4 a = nb4.a();
        c05 i = ju8Var.i();
        try {
            x69 x69Var = x69.c;
            x69Var.getClass();
            e4a a2 = x69Var.a(i.getClass());
            bh0 bh0Var = pm2Var.b;
            if (bh0Var == null) {
                bh0Var = new bh0(pm2Var);
            }
            a2.i(i, bh0Var, a);
            a2.c(i);
            if (c05.f(i, true)) {
                return (ju8) i;
            }
            throw new ez5(new z7f().getMessage());
        } catch (ez5 e) {
            if (e.a) {
                throw new ez5(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof ez5) {
                throw ((ez5) e2.getCause());
            }
            throw new ez5(e2.getMessage(), e2);
        } catch (z7f e3) {
            throw new ez5(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof ez5) {
                throw ((ez5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // c05
    public final Object c(int i) {
        t88 t88Var;
        switch (nu8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new dd9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", iu8.a});
            case 3:
                return new ju8();
            case 4:
                return new hu8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                t88 t88Var2 = PARSER;
                if (t88Var2 != null) {
                    return t88Var2;
                }
                synchronized (ju8.class) {
                    t88Var = PARSER;
                    if (t88Var == null) {
                        t88Var = new b05();
                        PARSER = t88Var;
                    }
                }
                return t88Var;
            default:
                i3g.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final xr6 m() {
        xr6 xr6Var = this.preferences_;
        if (xr6Var.a) {
            return xr6Var;
        }
        xr6 c = xr6Var.c();
        this.preferences_ = c;
        return c;
    }
}
