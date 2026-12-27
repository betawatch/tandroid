// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cvd extends d86 {
    public static final /* synthetic */ long h = cz.a.objectFieldOffset(cvd.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public uv3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // d86
    public final boolean k() {
        return true;
    }

    @Override // d86
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = cz.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                n(intVolatile);
                throw null;
            }
            cvd cvdVar = this;
            if (unsafe.compareAndSwapInt(cvdVar, h, intVolatile, 2)) {
                cvdVar.e.interrupt();
                unsafe.putIntVolatile(cvdVar, j, 3);
                return;
            }
            this = cvdVar;
        }
    }

    public final void m() {
        cvd cvdVar;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                cvdVar = this;
                if (unsafe.compareAndSwapInt(cvdVar, j, intVolatile, 1)) {
                    uv3 uv3Var = cvdVar.f;
                    if (uv3Var != null) {
                        uv3Var.dispose();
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
                cvdVar = this;
            }
            this = cvdVar;
        }
    }
}
