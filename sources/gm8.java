// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gm8 extends gv4 {
    private static final gm8 DEFAULT_INSTANCE;
    private static volatile d08 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private ll6 preferences_ = ll6.b;

    static {
        gm8 gm8Var = new gm8();
        DEFAULT_INSTANCE = gm8Var;
        gv4.j(gm8.class, gm8Var);
    }

    public static em8 n() {
        return (em8) ((ev4) DEFAULT_INSTANCE.c(5));
    }

    public static gm8 o(FileInputStream fileInputStream) {
        gm8 gm8Var = DEFAULT_INSTANCE;
        dl2 dl2Var = new dl2(fileInputStream);
        e84 a = e84.a();
        gv4 i = gm8Var.i();
        try {
            uy8 uy8Var = uy8.c;
            uy8Var.getClass();
            ow9 a2 = uy8Var.a(i.getClass());
            cf0 cf0Var = dl2Var.b;
            if (cf0Var == null) {
                cf0Var = new cf0(dl2Var);
            }
            a2.i(i, cf0Var, a);
            a2.c(i);
            if (gv4.f(i, true)) {
                return (gm8) i;
            }
            throw new bt5(new wbc().getMessage());
        } catch (bt5 e) {
            if (e.a) {
                throw new bt5(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof bt5) {
                throw ((bt5) e2.getCause());
            }
            throw new bt5(e2.getMessage(), e2);
        } catch (wbc e3) {
            throw new bt5(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof bt5) {
                throw ((bt5) e4.getCause());
            }
            throw e4;
        }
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
                return new d59(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", fm8.a});
            case 3:
                return new gm8();
            case 4:
                return new em8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                d08 d08Var2 = PARSER;
                if (d08Var2 != null) {
                    return d08Var2;
                }
                synchronized (gm8.class) {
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

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final ll6 m() {
        ll6 ll6Var = this.preferences_;
        if (ll6Var.a) {
            return ll6Var;
        }
        ll6 c = ll6Var.c();
        this.preferences_ = c;
        return c;
    }
}
