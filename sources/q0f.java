// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class q0f {
    public static void a(String str, t46 t46Var, s46 s46Var) {
        b(str, t46Var, s46Var, false);
    }

    public static void b(String str, t46 t46Var, s46 s46Var, boolean z) {
        if (z) {
            try {
                zl7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, t46Var, s46Var, true);
                    return;
                } else {
                    s46Var.r(e);
                    lf4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                s46Var.r(e2);
                lf4.g(e2, true);
                return;
            } catch (Throwable th) {
                s46Var.r(null);
                lf4.g(th, false);
                return;
            }
        }
        x0f.a().c(str).addOnSuccessListener(new c35((Object) t46Var, (byte) 21)).addOnFailureListener(new c35((Object) s46Var, (byte) 22));
    }
}
