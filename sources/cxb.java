// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cxb extends ez5 {
    public static final /* synthetic */ long h = qx.a.objectFieldOffset(cxb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public fr3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // ez5
    public final boolean k() {
        return true;
    }

    @Override // ez5
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = qx.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                n(intVolatile);
                throw null;
            }
            cxb cxbVar = this;
            if (unsafe.compareAndSwapInt(cxbVar, h, intVolatile, 2)) {
                cxbVar.e.interrupt();
                unsafe.putIntVolatile(cxbVar, j, 3);
                return;
            }
            this = cxbVar;
        }
    }

    public final void m() {
        cxb cxbVar;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                cxbVar = this;
                if (unsafe.compareAndSwapInt(cxbVar, j, intVolatile, 1)) {
                    fr3 fr3Var = cxbVar.f;
                    if (fr3Var != null) {
                        fr3Var.dispose();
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
                cxbVar = this;
            }
            this = cxbVar;
        }
    }
}
