// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class sk6 {
    public static final /* synthetic */ long a = cy.a.objectFieldOffset(sk6.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new uk6(8, false);

    public final boolean a(Runnable runnable) {
        sk6 sk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            uk6 uk6Var = (uk6) unsafe.getObjectVolatile(this, j);
            int a2 = uk6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                uk6 c = uk6Var.c();
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    sk6Var = this;
                    if (!unsafe2.compareAndSwapObject(sk6Var, a, uk6Var, c) && unsafe2.getObjectVolatile(sk6Var, j) == uk6Var) {
                        this = sk6Var;
                    }
                }
            } else {
                if (a2 == 2) {
                    return false;
                }
                sk6Var = this;
            }
            this = sk6Var;
        }
    }

    public final void b() {
        sk6 sk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            uk6 uk6Var = (uk6) unsafe.getObjectVolatile(this, j);
            if (uk6Var.b()) {
                return;
            }
            uk6 c = uk6Var.c();
            while (true) {
                sk6Var = this;
                if (!cy.a.compareAndSwapObject(sk6Var, a, uk6Var, c) && cy.a.getObjectVolatile(sk6Var, j) == uk6Var) {
                    this = sk6Var;
                }
            }
            this = sk6Var;
        }
    }

    public final int c() {
        uk6 uk6Var = (uk6) cy.a.getObjectVolatile(this, a);
        uk6Var.getClass();
        long longVolatile = cy.a.getLongVolatile(uk6Var, uk6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        sk6 sk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            uk6 uk6Var = (uk6) unsafe.getObjectVolatile(this, j);
            Object d = uk6Var.d();
            if (d != uk6.e) {
                return d;
            }
            uk6 c = uk6Var.c();
            while (true) {
                sk6Var = this;
                if (!cy.a.compareAndSwapObject(sk6Var, a, uk6Var, c) && cy.a.getObjectVolatile(sk6Var, j) == uk6Var) {
                    this = sk6Var;
                }
            }
            this = sk6Var;
        }
    }
}
