// default package

import android.os.Looper;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ks extends o6f {
    public static volatile ks b;
    public final xe3 a = new xe3();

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
        xe3 xe3Var = this.a;
        if (xe3Var.c == null) {
            synchronized (xe3Var.a) {
                if (xe3Var.c == null) {
                    xe3Var.c = xe3.a(Looper.getMainLooper());
                }
            }
        }
        xe3Var.c.post(runnable);
    }
}
