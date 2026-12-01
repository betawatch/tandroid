// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class lxe {
    public static void a(String str, h26 h26Var, g26 g26Var) {
        b(str, h26Var, g26Var, false);
    }

    public static void b(String str, h26 h26Var, g26 g26Var, boolean z) {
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
                    b(str, h26Var, g26Var, true);
                    return;
                } else {
                    g26Var.o(e);
                    ae4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                g26Var.o(e2);
                ae4.g(e2, true);
                return;
            } catch (Throwable th) {
                g26Var.o(null);
                ae4.g(th, false);
                return;
            }
        }
        mxe.a().c(str).addOnSuccessListener(new u25((Object) h26Var, (byte) 20)).addOnFailureListener(new u25((Object) g26Var, (byte) 21));
    }
}
