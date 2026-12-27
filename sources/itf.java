// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class itf {
    public static final /* synthetic */ int a = 0;

    static {
        int i = ntf.G;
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
            int i = grf.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            grf.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static krg b(int i, int i2, yk0 yk0Var, String str, iug iugVar) {
        try {
            rsg s = ktg.s();
            int i3 = yk0Var.a;
            s.b();
            ktg.r((ktg) s.b, i3);
            String str2 = yk0Var.c;
            s.b();
            ktg.o((ktg) s.b, str2);
            int i4 = yk0Var.b;
            if (i4 != 0) {
                s.b();
                ktg.p((ktg) s.b, i4);
            }
            if (i != 0) {
                s.b();
                ktg.q((ktg) s.b, i);
            }
            if (str != null) {
                s.b();
                ktg.n((ktg) s.b, str);
            }
            yqg u = krg.u();
            u.c(s);
            u.b();
            krg.t((krg) u.b, i2);
            if (!iugVar.equals(iug.b)) {
                u.b();
                krg.p((krg) u.b, iugVar);
            }
            return (krg) u.a();
        } catch (Throwable th) {
            grf.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static ksg c(int i, iug iugVar) {
        try {
            srg s = ksg.s();
            s.b();
            ksg.r((ksg) s.b, i);
            if (!iugVar.equals(iug.b)) {
                s.b();
                ksg.o((ksg) s.b, iugVar);
            }
            return (ksg) s.a();
        } catch (Exception e) {
            grf.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
