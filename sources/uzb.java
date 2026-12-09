// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uzb extends z06 {
    public static final /* synthetic */ long h = cy.a.objectFieldOffset(uzb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public or3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // z06
    public final boolean k() {
        return true;
    }

    @Override // z06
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
            uzb uzbVar = this;
            if (unsafe.compareAndSwapInt(uzbVar, h, intVolatile, 2)) {
                uzbVar.e.interrupt();
                unsafe.putIntVolatile(uzbVar, j, 3);
                return;
            }
            this = uzbVar;
        }
    }

    public final void m() {
        uzb uzbVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                uzbVar = this;
                if (unsafe.compareAndSwapInt(uzbVar, j, intVolatile, 1)) {
                    or3 or3Var = uzbVar.f;
                    if (or3Var != null) {
                        or3Var.dispose();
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
                uzbVar = this;
            }
            this = uzbVar;
        }
    }
}
