// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class cxb extends gz5 {
    public static final /* synthetic */ long h = rx.a.objectFieldOffset(cxb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public gr3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // gz5
    public final boolean k() {
        return true;
    }

    @Override // gz5
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = rx.a;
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
            Unsafe unsafe = rx.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                cxbVar = this;
                if (unsafe.compareAndSwapInt(cxbVar, j, intVolatile, 1)) {
                    gr3 gr3Var = cxbVar.f;
                    if (gr3Var != null) {
                        gr3Var.dispose();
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
