// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ru8 extends gz4 {
    private static final ru8 DEFAULT_INSTANCE;
    private static volatile o88 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private tr6 preferences_ = tr6.b;

    static {
        ru8 ru8Var = new ru8();
        DEFAULT_INSTANCE = ru8Var;
        gz4.j(ru8.class, ru8Var);
    }

    public static pu8 n() {
        return (pu8) ((ez4) DEFAULT_INSTANCE.c(5));
    }

    public static ru8 o(FileInputStream fileInputStream) {
        ru8 ru8Var = DEFAULT_INSTANCE;
        en2 en2Var = new en2(fileInputStream);
        ra4 a = ra4.a();
        gz4 i = ru8Var.i();
        try {
            q79 q79Var = q79.c;
            q79Var.getClass();
            z4a a2 = q79Var.a(i.getClass());
            lg0 lg0Var = en2Var.b;
            if (lg0Var == null) {
                lg0Var = new lg0(en2Var);
            }
            a2.i(i, lg0Var, a);
            a2.c(i);
            if (gz4.f(i, true)) {
                return (ru8) i;
            }
            throw new zy5(new dmc().getMessage());
        } catch (dmc e) {
            throw new zy5(e.getMessage());
        } catch (zy5 e2) {
            if (e2.a) {
                throw new zy5(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zy5) {
                throw ((zy5) e3.getCause());
            }
            throw new zy5(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zy5) {
                throw ((zy5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // gz4
    public final Object c(int i) {
        o88 o88Var;
        switch (vu8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new wd9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", qu8.a});
            case 3:
                return new ru8();
            case 4:
                return new pu8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                o88 o88Var2 = PARSER;
                if (o88Var2 != null) {
                    return o88Var2;
                }
                synchronized (ru8.class) {
                    o88Var = PARSER;
                    if (o88Var == null) {
                        o88Var = new fz4();
                        PARSER = o88Var;
                    }
                }
                return o88Var;
            default:
                hed.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final tr6 m() {
        tr6 tr6Var = this.preferences_;
        if (tr6Var.a) {
            return tr6Var;
        }
        tr6 c = tr6Var.c();
        this.preferences_ = c;
        return c;
    }
}
