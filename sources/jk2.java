// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jk2 extends d76 {
    public final ad1 e;

    public jk2(ad1 ad1Var) {
        this.e = ad1Var;
    }

    @Override // d76
    public final boolean k() {
        return true;
    }

    @Override // d76
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        n76 j = j();
        ad1 ad1Var = this.e;
        Throwable p = ad1Var.p(j);
        if (ad1Var.w()) {
            nu3 nu3Var = (nu3) ad1Var.d;
            long j2 = nu3.n;
            loop0: while (true) {
                Object objectVolatile = ey.a.getObjectVolatile(nu3Var, j2);
                cv3 cv3Var = hd8.b;
                if (j36.a(objectVolatile, cv3Var)) {
                    do {
                        unsafe = ey.a;
                        if (unsafe.compareAndSwapObject(nu3Var, nu3.n, cv3Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(nu3Var, j2) == cv3Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = ey.a;
                        if (unsafe2.compareAndSwapObject(nu3Var, nu3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(nu3Var, j2) == objectVolatile);
                }
            }
        }
        ad1Var.m(p);
        if (ad1Var.w()) {
            return;
        }
        ad1Var.n();
    }
}
