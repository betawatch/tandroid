// default package

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tq8 extends by4 {
    private static final tq8 DEFAULT_INSTANCE;
    private static volatile n48 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private ro6 preferences_ = ro6.b;

    static {
        tq8 tq8Var = new tq8();
        DEFAULT_INSTANCE = tq8Var;
        by4.j(tq8.class, tq8Var);
    }

    public static rq8 n() {
        return (rq8) ((zx4) DEFAULT_INSTANCE.c(5));
    }

    public static tq8 o(FileInputStream fileInputStream) {
        tq8 tq8Var = DEFAULT_INSTANCE;
        lm2 lm2Var = new lm2(fileInputStream);
        w94 a = w94.a();
        by4 i = tq8Var.i();
        try {
            f39 f39Var = f39.c;
            f39Var.getClass();
            w0a a2 = f39Var.a(i.getClass());
            ag0 ag0Var = lm2Var.b;
            if (ag0Var == null) {
                ag0Var = new ag0(lm2Var);
            }
            a2.h(i, ag0Var, a);
            a2.c(i);
            if (by4.f(i, true)) {
                return (tq8) i;
            }
            throw new fw5(new ugc().getMessage());
        } catch (fw5 e) {
            if (e.a) {
                throw new fw5(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof fw5) {
                throw ((fw5) e2.getCause());
            }
            throw new fw5(e2.getMessage(), e2);
        } catch (ugc e3) {
            throw new fw5(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof fw5) {
                throw ((fw5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // by4
    public final Object c(int i) {
        n48 n48Var;
        switch (xq8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new o99(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", sq8.a});
            case 3:
                return new tq8();
            case 4:
                return new rq8(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                n48 n48Var2 = PARSER;
                if (n48Var2 != null) {
                    return n48Var2;
                }
                synchronized (tq8.class) {
                    n48Var = PARSER;
                    if (n48Var == null) {
                        n48Var = new ay4();
                        PARSER = n48Var;
                    }
                }
                return n48Var;
            default:
                b8d.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final ro6 m() {
        ro6 ro6Var = this.preferences_;
        if (ro6Var.a) {
            return ro6Var;
        }
        ro6 c = ro6Var.c();
        this.preferences_ = c;
        return c;
    }
}
