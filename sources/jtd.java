// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class jtd {
    public static final /* synthetic */ int a = 0;

    static {
        int i = otd.D;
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
            int i = hrd.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static ore b(int i, int i2, ri0 ri0Var, String str, nue nueVar) {
        try {
            vse s = ote.s();
            int i3 = ri0Var.a;
            s.b();
            ote.r((ote) s.b, i3);
            String str2 = ri0Var.c;
            s.b();
            ote.o((ote) s.b, str2);
            int i4 = ri0Var.b;
            if (i4 != 0) {
                s.b();
                ote.p((ote) s.b, i4);
            }
            if (i != 0) {
                s.b();
                ote.q((ote) s.b, i);
            }
            if (str != null) {
                s.b();
                ote.n((ote) s.b, str);
            }
            cre u = ore.u();
            u.c(s);
            u.b();
            ore.t((ore) u.b, i2);
            if (!nueVar.equals(nue.b)) {
                u.b();
                ore.p((ore) u.b, nueVar);
            }
            return (ore) u.a();
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static ose c(int i, nue nueVar) {
        try {
            wre s = ose.s();
            s.b();
            ose.r((ose) s.b, i);
            if (!nueVar.equals(nue.b)) {
                s.b();
                ose.o((ose) s.b, nueVar);
            }
            return (ose) s.a();
        } catch (Exception e) {
            hrd.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
