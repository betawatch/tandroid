// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class e3f {
    public static void a(String str, u56 u56Var, t56 t56Var) {
        b(str, u56Var, t56Var, false);
    }

    public static void b(String str, u56 u56Var, t56 t56Var, boolean z) {
        if (z) {
            try {
                cn7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, u56Var, t56Var, true);
                    return;
                } else {
                    t56Var.k(e);
                    cg4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                t56Var.k(e2);
                cg4.g(e2, true);
                return;
            } catch (Throwable th) {
                t56Var.k(null);
                cg4.g(th, false);
                return;
            }
        }
        f3f.a().c(str).addOnSuccessListener(new c65((Object) u56Var, (byte) 20)).addOnFailureListener(new c65((Object) t56Var, (byte) 21));
    }
}
