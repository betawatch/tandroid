// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ggf {
    public static void a(String str, hc6 hc6Var, gc6 gc6Var) {
        b(str, hc6Var, gc6Var, false);
    }

    public static void b(String str, hc6 hc6Var, gc6 gc6Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (fu7.b) {
                    try {
                        fu7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, hc6Var, gc6Var, true);
                    return;
                } else {
                    gc6Var.j(e);
                    tk4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                gc6Var.j(e2);
                tk4.g(e2, true);
                return;
            } catch (Throwable th) {
                gc6Var.j(null);
                tk4.g(th, false);
                return;
            }
        }
        hgf.a().d(str).addOnSuccessListener(new g75((Object) hc6Var, (byte) 23)).addOnFailureListener(new g75((Object) gc6Var, (byte) 24));
    }
}
