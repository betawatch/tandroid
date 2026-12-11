// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pzb extends x06 {
    public static final /* synthetic */ long h = ay.a.objectFieldOffset(pzb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public nr3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // x06
    public final boolean k() {
        return true;
    }

    @Override // x06
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = ay.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                n(intVolatile);
                throw null;
            }
            pzb pzbVar = this;
            if (unsafe.compareAndSwapInt(pzbVar, h, intVolatile, 2)) {
                pzbVar.e.interrupt();
                unsafe.putIntVolatile(pzbVar, j, 3);
                return;
            }
            this = pzbVar;
        }
    }

    public final void m() {
        pzb pzbVar;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                pzbVar = this;
                if (unsafe.compareAndSwapInt(pzbVar, j, intVolatile, 1)) {
                    nr3 nr3Var = pzbVar.f;
                    if (nr3Var != null) {
                        nr3Var.dispose();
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
                pzbVar = this;
            }
            this = pzbVar;
        }
    }
}
