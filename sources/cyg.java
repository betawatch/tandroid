// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class cyg {
    public static void a(String str, xb6 xb6Var, wb6 wb6Var) {
        b(str, xb6Var, wb6Var, false);
    }

    public static void b(String str, xb6 xb6Var, wb6 wb6Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (nt7.b) {
                    try {
                        nt7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, xb6Var, wb6Var, true);
                    return;
                } else {
                    wb6Var.n(e);
                    lk4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                wb6Var.n(e2);
                lk4.g(e2, true);
                return;
            } catch (Throwable th) {
                wb6Var.n(null);
                lk4.g(th, false);
                return;
            }
        }
        dyg.a().d(str).addOnSuccessListener(new s55((Object) xb6Var, (byte) 24)).addOnFailureListener(new s55((Object) wb6Var, (byte) 25));
    }
}
