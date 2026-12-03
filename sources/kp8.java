// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class kp8 extends sx4 {
    private static final kp8 DEFAULT_INSTANCE;
    private static volatile f38 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private go6 preferences_ = go6.b;

    static {
        kp8 kp8Var = new kp8();
        DEFAULT_INSTANCE = kp8Var;
        sx4.j(kp8.class, kp8Var);
    }

    public static ip8 n() {
        return (ip8) ((qx4) DEFAULT_INSTANCE.c(5));
    }

    public static kp8 o(FileInputStream fileInputStream) {
        kp8 kp8Var = DEFAULT_INSTANCE;
        lm2 lm2Var = new lm2(fileInputStream);
        w94 a = w94.a();
        sx4 i = kp8Var.i();
        try {
            y19 y19Var = y19.c;
            y19Var.getClass();
            pz9 a2 = y19Var.a(i.getClass());
            zf0 zf0Var = lm2Var.b;
            if (zf0Var == null) {
                zf0Var = new zf0(lm2Var);
            }
            a2.h(i, zf0Var, a);
            a2.c(i);
            if (sx4.f(i, true)) {
                return (kp8) i;
            }
            throw new wv5(new ffc().getMessage());
        } catch (ffc e) {
            throw new wv5(e.getMessage());
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof wv5) {
                throw ((wv5) e2.getCause());
            }
            throw e2;
        } catch (wv5 e3) {
            if (e3.a) {
                throw new wv5(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof wv5) {
                throw ((wv5) e4.getCause());
            }
            throw new wv5(e4.getMessage(), e4);
        }
    }

    @Override // sx4
    public final Object c(int i) {
        f38 f38Var;
        switch (op8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new f89(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", jp8.a});
            case 3:
                return new kp8();
            case 4:
                return new ip8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                f38 f38Var2 = PARSER;
                if (f38Var2 != null) {
                    return f38Var2;
                }
                synchronized (kp8.class) {
                    f38Var = PARSER;
                    if (f38Var == null) {
                        f38Var = new rx4();
                        PARSER = f38Var;
                    }
                }
                return f38Var;
            default:
                h7d.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final go6 m() {
        go6 go6Var = this.preferences_;
        if (go6Var.a) {
            return go6Var;
        }
        go6 c = go6Var.c();
        this.preferences_ = c;
        return c;
    }
}
