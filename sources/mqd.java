// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class mqd {
    public static final /* synthetic */ int a = 0;

    static {
        int i = rqd.D;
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
            int i = lod.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static toe b(int i, int i2, gi0 gi0Var, String str, rre rreVar) {
        try {
            aqe s = tqe.s();
            int i3 = gi0Var.a;
            s.b();
            tqe.r((tqe) s.b, i3);
            String str2 = gi0Var.c;
            s.b();
            tqe.o((tqe) s.b, str2);
            int i4 = gi0Var.b;
            if (i4 != 0) {
                s.b();
                tqe.p((tqe) s.b, i4);
            }
            if (i != 0) {
                s.b();
                tqe.q((tqe) s.b, i);
            }
            if (str != null) {
                s.b();
                tqe.n((tqe) s.b, str);
            }
            hoe u = toe.u();
            u.c(s);
            u.b();
            toe.t((toe) u.b, i2);
            if (!rreVar.equals(rre.b)) {
                u.b();
                toe.p((toe) u.b, rreVar);
            }
            return (toe) u.a();
        } catch (Throwable th) {
            lod.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static tpe c(int i, rre rreVar) {
        try {
            bpe s = tpe.s();
            s.b();
            tpe.r((tpe) s.b, i);
            if (!rreVar.equals(rre.b)) {
                s.b();
                tpe.o((tpe) s.b, rreVar);
            }
            return (tpe) s.a();
        } catch (Exception e) {
            lod.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
