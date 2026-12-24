// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class b4c extends j26 {
    public static final /* synthetic */ long h = cy.a.objectFieldOffset(b4c.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public hs3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // j26
    public final boolean k() {
        return true;
    }

    @Override // j26
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                n(intVolatile);
                throw null;
            }
            b4c b4cVar = this;
            if (unsafe.compareAndSwapInt(b4cVar, h, intVolatile, 2)) {
                b4cVar.e.interrupt();
                unsafe.putIntVolatile(b4cVar, j, 3);
                return;
            }
            this = b4cVar;
        }
    }

    public final void m() {
        b4c b4cVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                b4cVar = this;
                if (unsafe.compareAndSwapInt(b4cVar, j, intVolatile, 1)) {
                    hs3 hs3Var = b4cVar.f;
                    if (hs3Var != null) {
                        hs3Var.dispose();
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
                b4cVar = this;
            }
            this = b4cVar;
        }
    }
}
