// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class jye {
    public static void a(String str, c36 c36Var, b36 b36Var) {
        b(str, c36Var, b36Var, false);
    }

    public static void b(String str, c36 c36Var, b36 b36Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (pk7.b) {
                    try {
                        pk7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, c36Var, b36Var, true);
                    return;
                } else {
                    b36Var.l(e);
                    ve4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                b36Var.l(e2);
                ve4.g(e2, true);
                return;
            } catch (Throwable th) {
                b36Var.l(null);
                ve4.g(th, false);
                return;
            }
        }
        kye.a().c(str).addOnSuccessListener(new p35((Object) c36Var, (byte) 20)).addOnFailureListener(new p35((Object) b36Var, (byte) 21));
    }
}
