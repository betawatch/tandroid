// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class mxe {
    public static void a(String str, g26 g26Var, f26 f26Var) {
        b(str, g26Var, f26Var, false);
    }

    public static void b(String str, g26 g26Var, f26 f26Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (vj7.b) {
                    try {
                        vj7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, g26Var, f26Var, true);
                    return;
                } else {
                    f26Var.l(e);
                    zd4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                f26Var.l(e2);
                zd4.g(e2, true);
                return;
            } catch (Throwable th) {
                f26Var.l(null);
                zd4.g(th, false);
                return;
            }
        }
        nxe.a().c(str).addOnSuccessListener(new t25((Object) g26Var, (byte) 20)).addOnFailureListener(new t25((Object) f26Var, (byte) 21));
    }
}
