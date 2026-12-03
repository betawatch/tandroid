// default package

import android.os.Looper;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class js extends p6f {
    public static volatile js b;
    public final we3 a = new we3();

    public static js a() {
        if (b != null) {
            return b;
        }
        synchronized (js.class) {
            if (b == null) {
                b = new js();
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
