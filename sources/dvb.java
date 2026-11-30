// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dvb extends mx5 {
    public static final /* synthetic */ long h = ex.a.objectFieldOffset(dvb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public rp3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // mx5
    public final boolean k() {
        return true;
    }

    @Override // mx5
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                n(intVolatile);
                throw null;
            }
            dvb dvbVar = this;
            if (unsafe.compareAndSwapInt(dvbVar, h, intVolatile, 2)) {
                dvbVar.e.interrupt();
                unsafe.putIntVolatile(dvbVar, j, 3);
                return;
            }
            this = dvbVar;
        }
    }

    public final void m() {
        dvb dvbVar;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                dvbVar = this;
                if (unsafe.compareAndSwapInt(dvbVar, j, intVolatile, 1)) {
                    rp3 rp3Var = dvbVar.f;
                    if (rp3Var != null) {
                        rp3Var.dispose();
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
                dvbVar = this;
            }
            this = dvbVar;
        }
    }
}
