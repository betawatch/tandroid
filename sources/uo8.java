// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class uo8 extends yw4 {
    private static final uo8 DEFAULT_INSTANCE;
    private static volatile o28 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private nn6 preferences_ = nn6.b;

    static {
        uo8 uo8Var = new uo8();
        DEFAULT_INSTANCE = uo8Var;
        yw4.j(uo8.class, uo8Var);
    }

    public static so8 n() {
        return (so8) ((ww4) DEFAULT_INSTANCE.c(5));
    }

    public static uo8 o(FileInputStream fileInputStream) {
        uo8 uo8Var = DEFAULT_INSTANCE;
        xl2 xl2Var = new xl2(fileInputStream);
        c94 a = c94.a();
        yw4 i = uo8Var.i();
        try {
            g19 g19Var = g19.c;
            g19Var.getClass();
            yy9 a2 = g19Var.a(i.getClass());
            mf0 mf0Var = xl2Var.b;
            if (mf0Var == null) {
                mf0Var = new mf0(xl2Var);
            }
            a2.h(i, mf0Var, a);
            a2.c(i);
            if (yw4.f(i, true)) {
                return (uo8) i;
            }
            throw new cv5(new iec().getMessage());
        } catch (cv5 e) {
            if (e.a) {
                throw new cv5(e.getMessage(), e);
            }
            throw e;
        } catch (iec e2) {
            throw new cv5(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof cv5) {
                throw ((cv5) e3.getCause());
            }
            throw new cv5(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof cv5) {
                throw ((cv5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // yw4
    public final Object c(int i) {
        o28 o28Var;
        switch (yo8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new l79(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", to8.a});
            case 3:
                return new uo8();
            case 4:
                return new so8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                o28 o28Var2 = PARSER;
                if (o28Var2 != null) {
                    return o28Var2;
                }
                synchronized (uo8.class) {
                    o28Var = PARSER;
                    if (o28Var == null) {
                        o28Var = new xw4();
                        PARSER = o28Var;
                    }
                }
                return o28Var;
            default:
                s5d.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final nn6 m() {
        nn6 nn6Var = this.preferences_;
        if (nn6Var.a) {
            return nn6Var;
        }
        nn6 c = nn6Var.c();
        this.preferences_ = c;
        return c;
    }
}
