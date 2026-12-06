// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class azb extends vz5 {
    public static final /* synthetic */ long h = wx.a.objectFieldOffset(azb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public lr3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // vz5
    public final boolean k() {
        return true;
    }

    @Override // vz5
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = wx.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                n(intVolatile);
                throw null;
            }
            azb azbVar = this;
            if (unsafe.compareAndSwapInt(azbVar, h, intVolatile, 2)) {
                azbVar.e.interrupt();
                unsafe.putIntVolatile(azbVar, j, 3);
                return;
            }
            this = azbVar;
        }
    }

    public final void m() {
        azb azbVar;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                azbVar = this;
                if (unsafe.compareAndSwapInt(azbVar, j, intVolatile, 1)) {
                    lr3 lr3Var = azbVar.f;
                    if (lr3Var != null) {
                        lr3Var.dispose();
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
                azbVar = this;
            }
            this = azbVar;
        }
    }
}
