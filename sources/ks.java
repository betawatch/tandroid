// default package

import android.os.Looper;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ks extends h8f {
    public static volatile ks b;
    public final we3 a = new we3();

    public static ks a() {
        if (b != null) {
            return b;
        }
        synchronized (ks.class) {
            if (b == null) {
                b = new ks();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        we3 we3Var = this.a;
        if (we3Var.c == null) {
            synchronized (we3Var.a) {
                if (we3Var.c == null) {
                    we3Var.c = we3.a(Looper.getMainLooper());
                }
            }
        }
        we3Var.c.post(runnable);
    }
}
