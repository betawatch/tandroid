// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract /* synthetic */ class gwg {
    public static final /* synthetic */ int a = 0;

    static {
        int i = lwg.G;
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
            int i = fug.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            fug.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static huh b(int i, int i2, yj0 yj0Var, String str, fxh fxhVar) {
        try {
            ovh s = hwh.s();
            int i3 = yj0Var.a;
            s.b();
            hwh.r((hwh) s.b, i3);
            String str2 = yj0Var.c;
            s.b();
            hwh.o((hwh) s.b, str2);
            int i4 = yj0Var.b;
            if (i4 != 0) {
                s.b();
                hwh.p((hwh) s.b, i4);
            }
            if (i != 0) {
                s.b();
                hwh.q((hwh) s.b, i);
            }
            if (str != null) {
                s.b();
                hwh.n((hwh) s.b, str);
            }
            vth u = huh.u();
            u.c(s);
            u.b();
            huh.t((huh) u.b, i2);
            if (!fxhVar.equals(fxh.b)) {
                u.b();
                huh.p((huh) u.b, fxhVar);
            }
            return (huh) u.a();
        } catch (Throwable th) {
            fug.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static hvh c(int i, fxh fxhVar) {
        try {
            puh s = hvh.s();
            s.b();
            hvh.r((hvh) s.b, i);
            if (!fxhVar.equals(fxh.b)) {
                s.b();
                hvh.o((hvh) s.b, fxhVar);
            }
            return (hvh) s.a();
        } catch (Exception e) {
            fug.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
