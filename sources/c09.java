// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c09 extends b45 {
    private static final c09 DEFAULT_INSTANCE;
    private static volatile vd8 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private lx6 preferences_ = lx6.b;

    static {
        c09 c09Var = new c09();
        DEFAULT_INSTANCE = c09Var;
        b45.j(c09.class, c09Var);
    }

    public static a09 n() {
        return (a09) ((z35) DEFAULT_INSTANCE.c(5));
    }

    public static c09 o(FileInputStream fileInputStream) {
        c09 c09Var = DEFAULT_INSTANCE;
        cp2 cp2Var = new cp2(fileInputStream);
        af4 a = af4.a();
        b45 i = c09Var.i();
        try {
            cd9 cd9Var = cd9.c;
            cd9Var.getClass();
            cba a2 = cd9Var.a(i.getClass());
            uh0 uh0Var = cp2Var.b;
            if (uh0Var == null) {
                uh0Var = new uh0(cp2Var);
            }
            a2.i(i, uh0Var, a);
            a2.c(i);
            if (b45.f(i, true)) {
                return (c09) i;
            }
            throw new p46(new ece().getMessage());
        } catch (ece e) {
            throw new p46(e.getMessage());
        } catch (p46 e2) {
            if (e2.a) {
                throw new p46(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof p46) {
                throw ((p46) e3.getCause());
            }
            throw new p46(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof p46) {
                throw ((p46) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // b45
    public final Object c(int i) {
        vd8 vd8Var;
        switch (g09.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new lj9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b09.a});
            case 3:
                return new c09();
            case 4:
                return new a09(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                vd8 vd8Var2 = PARSER;
                if (vd8Var2 != null) {
                    return vd8Var2;
                }
                synchronized (c09.class) {
                    vd8Var = PARSER;
                    if (vd8Var == null) {
                        vd8Var = new a45();
                        PARSER = vd8Var;
                    }
                }
                return vd8Var;
            default:
                j9f.a();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final lx6 m() {
        lx6 lx6Var = this.preferences_;
        if (lx6Var.a) {
            return lx6Var;
        }
        lx6 c = lx6Var.c();
        this.preferences_ = c;
        return c;
    }
}
