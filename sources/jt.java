// default package

import android.os.Looper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jt extends vzh {
    public static volatile jt b;
    public final rf3 a = new rf3();

    public static jt a() {
        if (b != null) {
            return b;
        }
        synchronized (jt.class) {
            if (b == null) {
                b = new jt();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        rf3 rf3Var = this.a;
        if (rf3Var.c == null) {
            synchronized (rf3Var.a) {
                if (rf3Var.c == null) {
                    rf3Var.c = rf3.a(Looper.getMainLooper());
                }
            }
        }
        rf3Var.c.post(runnable);
    }
}
