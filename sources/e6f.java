// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class e6f {
    public static void a(String str, g66 g66Var, f66 f66Var) {
        b(str, g66Var, f66Var, false);
    }

    public static void b(String str, g66 g66Var, f66 f66Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (eo7.b) {
                    try {
                        eo7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, g66Var, f66Var, true);
                    return;
                } else {
                    f66Var.l(e);
                    zf4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                f66Var.l(e2);
                zf4.g(e2, true);
                return;
            } catch (Throwable th) {
                f66Var.l(null);
                zf4.g(th, false);
                return;
            }
        }
        f6f.a().d(str).addOnSuccessListener(new c45((Object) g66Var, (byte) 21)).addOnFailureListener(new c45((Object) f66Var, (byte) 22));
    }
}
