// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract /* synthetic */ class cwd {
    public static final /* synthetic */ int a = 0;

    static {
        int i = hwd.D;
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
            int i = bud.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static hue b(int i, int i2, kj0 kj0Var, String str, fxe fxeVar) {
        try {
            ove s = hwe.s();
            int i3 = kj0Var.a;
            s.b();
            hwe.r((hwe) s.b, i3);
            String str2 = kj0Var.c;
            s.b();
            hwe.o((hwe) s.b, str2);
            int i4 = kj0Var.b;
            if (i4 != 0) {
                s.b();
                hwe.p((hwe) s.b, i4);
            }
            if (i != 0) {
                s.b();
                hwe.q((hwe) s.b, i);
            }
            if (str != null) {
                s.b();
                hwe.n((hwe) s.b, str);
            }
            vte u = hue.u();
            u.c(s);
            u.b();
            hue.t((hue) u.b, i2);
            if (!fxeVar.equals(fxe.b)) {
                u.b();
                hue.p((hue) u.b, fxeVar);
            }
            return (hue) u.a();
        } catch (Throwable th) {
            bud.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static hve c(int i, fxe fxeVar) {
        try {
            pue s = hve.s();
            s.b();
            hve.r((hve) s.b, i);
            if (!fxeVar.equals(fxe.b)) {
                s.b();
                hve.o((hve) s.b, fxeVar);
            }
            return (hve) s.a();
        } catch (Exception e) {
            bud.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
