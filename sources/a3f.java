// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class a3f {
    public static void a(String str, r56 r56Var, q56 q56Var) {
        b(str, r56Var, q56Var, false);
    }

    public static void b(String str, r56 r56Var, q56 q56Var, boolean z) {
        if (z) {
            try {
                zm7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, r56Var, q56Var, true);
                    return;
                } else {
                    q56Var.k(e);
                    bg4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                q56Var.k(e2);
                bg4.g(e2, true);
                return;
            } catch (Throwable th) {
                q56Var.k(null);
                bg4.g(th, false);
                return;
            }
        }
        b3f.a().c(str).addOnSuccessListener(new z55((Object) r56Var, (byte) 20)).addOnFailureListener(new z55((Object) q56Var, (byte) 21));
    }
}
