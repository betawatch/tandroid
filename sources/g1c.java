// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class g1c extends t16 {
    public static final /* synthetic */ long h = cy.a.objectFieldOffset(g1c.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public bs3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // t16
    public final boolean k() {
        return true;
    }

    @Override // t16
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                n(intVolatile);
                throw null;
            }
            g1c g1cVar = this;
            if (unsafe.compareAndSwapInt(g1cVar, h, intVolatile, 2)) {
                g1cVar.e.interrupt();
                unsafe.putIntVolatile(g1cVar, j, 3);
                return;
            }
            this = g1cVar;
        }
    }

    public final void m() {
        g1c g1cVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                g1cVar = this;
                if (unsafe.compareAndSwapInt(g1cVar, j, intVolatile, 1)) {
                    bs3 bs3Var = g1cVar.f;
                    if (bs3Var != null) {
                        bs3Var.dispose();
                        return;
                    }
                    return;
                }
            } else {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        n(intVolatile);
                        throw null;
                    }
                }
                g1cVar = this;
            }
            this = g1cVar;
        }
    }
}
