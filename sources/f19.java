// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class f19 extends h45 {
    private static final f19 DEFAULT_INSTANCE;
    private static volatile af8 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private vx6 preferences_ = vx6.b;

    static {
        f19 f19Var = new f19();
        DEFAULT_INSTANCE = f19Var;
        h45.j(f19.class, f19Var);
    }

    public static d19 n() {
        return (d19) ((f45) DEFAULT_INSTANCE.c(5));
    }

    public static f19 o(FileInputStream fileInputStream) {
        f19 f19Var = DEFAULT_INSTANCE;
        lp2 lp2Var = new lp2(fileInputStream);
        if4 a = if4.a();
        h45 i = f19Var.i();
        try {
            ge9 ge9Var = ge9.c;
            ge9Var.getClass();
            jca a2 = ge9Var.a(i.getClass());
            xh0 xh0Var = lp2Var.b;
            if (xh0Var == null) {
                xh0Var = new xh0(lp2Var);
            }
            a2.i(i, xh0Var, a);
            a2.c(i);
            if (h45.f(i, true)) {
                return (f19) i;
            }
            throw new z46(new muc().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof z46) {
                throw ((z46) e.getCause());
            }
            throw new z46(e.getMessage(), e);
        } catch (muc e2) {
            throw new z46(e2.getMessage());
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof z46) {
                throw ((z46) e3.getCause());
            }
            throw e3;
        } catch (z46 e4) {
            if (e4.a) {
                throw new z46(e4.getMessage(), e4);
            }
            throw e4;
        }
    }

    @Override // h45
    public final Object c(int i) {
        af8 af8Var;
        switch (j19.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new rk9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", e19.a});
            case 3:
                return new f19();
            case 4:
                return new d19(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                af8 af8Var2 = PARSER;
                if (af8Var2 != null) {
                    return af8Var2;
                }
                synchronized (f19.class) {
                    af8Var = PARSER;
                    if (af8Var == null) {
                        af8Var = new g45();
                        PARSER = af8Var;
                    }
                }
                return af8Var;
            default:
                uod.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final vx6 m() {
        vx6 vx6Var = this.preferences_;
        if (vx6Var.a) {
            return vx6Var;
        }
        vx6 c = vx6Var.c();
        this.preferences_ = c;
        return c;
    }
}
