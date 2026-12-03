// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class hud {
    public static final /* synthetic */ int a = 0;

    static {
        int i = mud.D;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ":" + message;
            int i = gsd.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static mse b(int i, int i2, ej0 ej0Var, String str, kve kveVar) {
        try {
            tte s = mue.s();
            int i3 = ej0Var.a;
            s.b();
            mue.r((mue) s.b, i3);
            String str2 = ej0Var.c;
            s.b();
            mue.o((mue) s.b, str2);
            int i4 = ej0Var.b;
            if (i4 != 0) {
                s.b();
                mue.p((mue) s.b, i4);
            }
            if (i != 0) {
                s.b();
                mue.q((mue) s.b, i);
            }
            if (str != null) {
                s.b();
                mue.n((mue) s.b, str);
            }
            ase u = mse.u();
            u.c(s);
            u.b();
            mse.t((mse) u.b, i2);
            if (!kveVar.equals(kve.b)) {
                u.b();
                mse.p((mse) u.b, kveVar);
            }
            return (mse) u.a();
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static mte c(int i, kve kveVar) {
        try {
            use s = mte.s();
            s.b();
            mte.r((mte) s.b, i);
            if (!kveVar.equals(kve.b)) {
                s.b();
                mte.o((mte) s.b, kveVar);
            }
            return (mte) s.a();
        } catch (Exception e) {
            gsd.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
