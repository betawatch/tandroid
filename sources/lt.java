// default package

import android.os.Looper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lt extends rdi {
    public static volatile lt b;
    public final xc3 a = new xc3();

    public static lt a() {
        if (b != null) {
            return b;
        }
        synchronized (lt.class) {
            if (b == null) {
                b = new lt();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        xc3 xc3Var = this.a;
        if (xc3Var.c == null) {
            synchronized (xc3Var.a) {
                if (xc3Var.c == null) {
                    xc3Var.c = xc3.a(Looper.getMainLooper());
                }
            }
        }
        xc3Var.c.post(runnable);
    }
}
