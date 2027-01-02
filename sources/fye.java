// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fye extends zw5 {
    public static final /* synthetic */ long h = iy.a.objectFieldOffset(fye.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public vp3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // zw5
    public final boolean k() {
        return true;
    }

    @Override // zw5
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = iy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                n(intVolatile);
                throw null;
            }
            fye fyeVar = this;
            if (unsafe.compareAndSwapInt(fyeVar, h, intVolatile, 2)) {
                fyeVar.e.interrupt();
                unsafe.putIntVolatile(fyeVar, j, 3);
                return;
            }
            this = fyeVar;
        }
    }

    public final void m() {
        fye fyeVar;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                fyeVar = this;
                if (unsafe.compareAndSwapInt(fyeVar, j, intVolatile, 1)) {
                    vp3 vp3Var = fyeVar.f;
                    if (vp3Var != null) {
                        vp3Var.dispose();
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
                fyeVar = this;
            }
            this = fyeVar;
        }
    }
}
