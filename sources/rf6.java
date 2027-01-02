// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class rf6 {
    public static final /* synthetic */ long a = iy.a.objectFieldOffset(rf6.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new tf6(8, false);

    public final boolean a(Runnable runnable) {
        rf6 rf6Var;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = a;
            tf6 tf6Var = (tf6) unsafe.getObjectVolatile(this, j);
            int a2 = tf6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                tf6 c = tf6Var.c();
                while (true) {
                    Unsafe unsafe2 = iy.a;
                    rf6Var = this;
                    if (!unsafe2.compareAndSwapObject(rf6Var, a, tf6Var, c) && unsafe2.getObjectVolatile(rf6Var, j) == tf6Var) {
                        this = rf6Var;
                    }
                }
            } else {
                if (a2 == 2) {
                    return false;
                }
                rf6Var = this;
            }
            this = rf6Var;
        }
    }

    public final void b() {
        rf6 rf6Var;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = a;
            tf6 tf6Var = (tf6) unsafe.getObjectVolatile(this, j);
            if (tf6Var.b()) {
                return;
            }
            tf6 c = tf6Var.c();
            while (true) {
                rf6Var = this;
                if (!iy.a.compareAndSwapObject(rf6Var, a, tf6Var, c) && iy.a.getObjectVolatile(rf6Var, j) == tf6Var) {
                    this = rf6Var;
                }
            }
            this = rf6Var;
        }
    }

    public final int c() {
        tf6 tf6Var = (tf6) iy.a.getObjectVolatile(this, a);
        tf6Var.getClass();
        long longVolatile = iy.a.getLongVolatile(tf6Var, tf6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        rf6 rf6Var;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = a;
            tf6 tf6Var = (tf6) unsafe.getObjectVolatile(this, j);
            Object d = tf6Var.d();
            if (d != tf6.e) {
                return d;
            }
            tf6 c = tf6Var.c();
            while (true) {
                rf6Var = this;
                if (!iy.a.compareAndSwapObject(rf6Var, a, tf6Var, c) && iy.a.getObjectVolatile(rf6Var, j) == tf6Var) {
                    this = rf6Var;
                }
            }
            this = rf6Var;
        }
    }
}
