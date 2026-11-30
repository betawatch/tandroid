// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fh2 extends mx5 {
    public final xa1 e;

    public fh2(xa1 xa1Var) {
        this.e = xa1Var;
    }

    @Override // mx5
    public final boolean k() {
        return true;
    }

    @Override // mx5
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        wx5 j = j();
        xa1 xa1Var = this.e;
        Throwable p = xa1Var.p(j);
        if (xa1Var.w()) {
            lp3 lp3Var = (lp3) xa1Var.d;
            long j2 = lp3.n;
            loop0: while (true) {
                Object objectVolatile = ex.a.getObjectVolatile(lp3Var, j2);
                sy5 sy5Var = pbc.b;
                if (xt5.a(objectVolatile, sy5Var)) {
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(lp3Var, lp3.n, sy5Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(lp3Var, j2) == sy5Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = ex.a;
                        if (unsafe2.compareAndSwapObject(lp3Var, lp3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(lp3Var, j2) == objectVolatile);
                }
            }
        }
        xa1Var.m(p);
        if (xa1Var.w()) {
            return;
        }
        xa1Var.n();
    }
}
