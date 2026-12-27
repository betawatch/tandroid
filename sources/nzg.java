// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class nzg {
    public static void a(String str, zb6 zb6Var, yb6 yb6Var) {
        b(str, zb6Var, yb6Var, false);
    }

    public static void b(String str, zb6 zb6Var, yb6 yb6Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (bu7.b) {
                    try {
                        bu7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, zb6Var, yb6Var, true);
                    return;
                } else {
                    yb6Var.n(e);
                    mk4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                yb6Var.n(e2);
                mk4.g(e2, true);
                return;
            } catch (Throwable th) {
                yb6Var.n(null);
                mk4.g(th, false);
                return;
            }
        }
        rzg.a().d(str).addOnSuccessListener(new t55((Object) zb6Var, (byte) 24)).addOnFailureListener(new t55((Object) yb6Var, (byte) 25));
    }
}
