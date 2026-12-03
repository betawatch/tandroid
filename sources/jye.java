// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class jye {
    public static void a(String str, a36 a36Var, z26 z26Var) {
        b(str, a36Var, z26Var, false);
    }

    public static void b(String str, a36 a36Var, z26 z26Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (ok7.b) {
                    try {
                        ok7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, a36Var, z26Var, true);
                    return;
                } else {
                    z26Var.l(e);
                    ue4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                z26Var.l(e2);
                ue4.g(e2, true);
                return;
            } catch (Throwable th) {
                z26Var.l(null);
                ue4.g(th, false);
                return;
            }
        }
        kye.a().c(str).addOnSuccessListener(new n35((Object) a36Var, (byte) 20)).addOnFailureListener(new n35((Object) z26Var, (byte) 21));
    }
}
