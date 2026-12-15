// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class n1c extends v16 {
    public static final /* synthetic */ long h = cy.a.objectFieldOffset(n1c.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public ds3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // v16
    public final boolean k() {
        return true;
    }

    @Override // v16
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
            n1c n1cVar = this;
            if (unsafe.compareAndSwapInt(n1cVar, h, intVolatile, 2)) {
                n1cVar.e.interrupt();
                unsafe.putIntVolatile(n1cVar, j, 3);
                return;
            }
            this = n1cVar;
        }
    }

    public final void m() {
        n1c n1cVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                n1cVar = this;
                if (unsafe.compareAndSwapInt(n1cVar, j, intVolatile, 1)) {
                    ds3 ds3Var = n1cVar.f;
                    if (ds3Var != null) {
                        ds3Var.dispose();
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
                n1cVar = this;
            }
            this = n1cVar;
        }
    }
}
