// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class std extends b86 {
    public static final /* synthetic */ long h = cz.a.objectFieldOffset(std.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public tv3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // b86
    public final boolean k() {
        return true;
    }

    @Override // b86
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
            std stdVar = this;
            if (unsafe.compareAndSwapInt(stdVar, h, intVolatile, 2)) {
                stdVar.e.interrupt();
                unsafe.putIntVolatile(stdVar, j, 3);
                return;
            }
            this = stdVar;
        }
    }

    public final void m() {
        std stdVar;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                stdVar = this;
                if (unsafe.compareAndSwapInt(stdVar, j, intVolatile, 1)) {
                    tv3 tv3Var = stdVar.f;
                    if (tv3Var != null) {
                        tv3Var.dispose();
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
                stdVar = this;
            }
            this = stdVar;
        }
    }
}
