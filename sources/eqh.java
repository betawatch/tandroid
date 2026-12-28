// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class eqh {
    public static void a(String str, b66 b66Var, a66 a66Var) {
        b(str, b66Var, a66Var, false);
    }

    public static void b(String str, b66 b66Var, a66 a66Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (ym7.b) {
                    try {
                        ym7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, b66Var, a66Var, true);
                    return;
                } else {
                    a66Var.o(e);
                    tg4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                a66Var.o(e2);
                tg4.g(e2, true);
                return;
            } catch (Throwable th) {
                a66Var.o(null);
                tg4.g(th, false);
                return;
            }
        }
        jqh.a().d(str).addOnSuccessListener(new s15((Object) b66Var, (byte) 24)).addOnFailureListener(new s15((Object) a66Var, (byte) 25));
    }
}
