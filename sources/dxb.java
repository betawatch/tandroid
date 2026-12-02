// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class dxb extends fz5 {
    public static final /* synthetic */ long h = qx.a.objectFieldOffset(dxb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public fr3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // fz5
    public final boolean k() {
        return true;
    }

    @Override // fz5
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
            dxb dxbVar = this;
            if (unsafe.compareAndSwapInt(dxbVar, h, intVolatile, 2)) {
                dxbVar.e.interrupt();
                unsafe.putIntVolatile(dxbVar, j, 3);
                return;
            }
            this = dxbVar;
        }
    }

    public final void m() {
        dxb dxbVar;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                dxbVar = this;
                if (unsafe.compareAndSwapInt(dxbVar, j, intVolatile, 1)) {
                    fr3 fr3Var = dxbVar.f;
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
                dxbVar = this;
            }
            this = dxbVar;
        }
    }
}
