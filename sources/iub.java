// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class iub extends ex5 {
    public static final /* synthetic */ long h = fy.a.objectFieldOffset(iub.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public lq3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // ex5
    public final boolean k() {
        return true;
    }

    @Override // ex5
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = fy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                n(intVolatile);
                throw null;
            }
            iub iubVar = this;
            if (unsafe.compareAndSwapInt(iubVar, h, intVolatile, 2)) {
                iubVar.e.interrupt();
                unsafe.putIntVolatile(iubVar, j, 3);
                return;
            }
            this = iubVar;
        }
    }

    public final void m() {
        iub iubVar;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                iubVar = this;
                if (unsafe.compareAndSwapInt(iubVar, j, intVolatile, 1)) {
                    lq3 lq3Var = iubVar.f;
                    if (lq3Var != null) {
                        lq3Var.dispose();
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
                iubVar = this;
            }
            this = iubVar;
        }
    }
}
