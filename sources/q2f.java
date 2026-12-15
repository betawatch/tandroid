// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class q2f {
    public static void a(String str, p56 p56Var, o56 o56Var) {
        b(str, p56Var, o56Var, false);
    }

    public static void b(String str, p56 p56Var, o56 o56Var, boolean z) {
        if (z) {
            try {
                wm7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, p56Var, o56Var, true);
                    return;
                } else {
                    o56Var.k(e);
                    zf4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                o56Var.k(e2);
                zf4.g(e2, true);
                return;
            } catch (Throwable th) {
                o56Var.k(null);
                zf4.g(th, false);
                return;
            }
        }
        r2f.a().c(str).addOnSuccessListener(new x55((Object) p56Var, (byte) 20)).addOnFailureListener(new x55((Object) o56Var, (byte) 21));
    }
}
