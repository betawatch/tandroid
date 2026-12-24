// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class gr6 {
    public static final /* synthetic */ long a = ez.a.objectFieldOffset(gr6.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new ir6(8, false);

    public final boolean a(Runnable runnable) {
        gr6 gr6Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = a;
            ir6 ir6Var = (ir6) unsafe.getObjectVolatile(this, j);
            int a2 = ir6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                ir6 c = ir6Var.c();
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    gr6Var = this;
                    if (!unsafe2.compareAndSwapObject(gr6Var, a, ir6Var, c) && unsafe2.getObjectVolatile(gr6Var, j) == ir6Var) {
                        this = gr6Var;
                    }
                }
            } else {
                if (a2 == 2) {
                    return false;
                }
                gr6Var = this;
            }
            this = gr6Var;
        }
    }

    public final void b() {
        gr6 gr6Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = a;
            ir6 ir6Var = (ir6) unsafe.getObjectVolatile(this, j);
            if (ir6Var.b()) {
                return;
            }
            ir6 c = ir6Var.c();
            while (true) {
                gr6Var = this;
                if (!ez.a.compareAndSwapObject(gr6Var, a, ir6Var, c) && ez.a.getObjectVolatile(gr6Var, j) == ir6Var) {
                    this = gr6Var;
                }
            }
            this = gr6Var;
        }
    }

    public final int c() {
        ir6 ir6Var = (ir6) ez.a.getObjectVolatile(this, a);
        ir6Var.getClass();
        long longVolatile = ez.a.getLongVolatile(ir6Var, ir6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        gr6 gr6Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = a;
            ir6 ir6Var = (ir6) unsafe.getObjectVolatile(this, j);
            Object d = ir6Var.d();
            if (d != ir6.e) {
                return d;
            }
            ir6 c = ir6Var.c();
            while (true) {
                gr6Var = this;
                if (!ez.a.compareAndSwapObject(gr6Var, a, ir6Var, c) && ez.a.getObjectVolatile(gr6Var, j) == ir6Var) {
                    this = gr6Var;
                }
            }
            this = gr6Var;
        }
    }
}
