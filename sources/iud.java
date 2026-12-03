// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract /* synthetic */ class iud {
    public static final /* synthetic */ int a = 0;

    static {
        int i = nud.D;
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
            int i = hsd.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static nse b(int i, int i2, ej0 ej0Var, String str, lve lveVar) {
        try {
            ute s = nue.s();
            int i3 = ej0Var.a;
            s.b();
            nue.r((nue) s.b, i3);
            String str2 = ej0Var.c;
            s.b();
            nue.o((nue) s.b, str2);
            int i4 = ej0Var.b;
            if (i4 != 0) {
                s.b();
                nue.p((nue) s.b, i4);
            }
            if (i != 0) {
                s.b();
                nue.q((nue) s.b, i);
            }
            if (str != null) {
                s.b();
                nue.n((nue) s.b, str);
            }
            bse u = nse.u();
            u.c(s);
            u.b();
            nse.t((nse) u.b, i2);
            if (!lveVar.equals(lve.b)) {
                u.b();
                nse.p((nse) u.b, lveVar);
            }
            return (nse) u.a();
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static nte c(int i, lve lveVar) {
        try {
            vse s = nte.s();
            s.b();
            nte.r((nte) s.b, i);
            if (!lveVar.equals(lve.b)) {
                s.b();
                nte.o((nte) s.b, lveVar);
            }
            return (nte) s.a();
        } catch (Exception e) {
            hsd.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
