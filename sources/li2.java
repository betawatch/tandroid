// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class li2 extends ez5 {
    public final vb1 e;

    public li2(vb1 vb1Var) {
        this.e = vb1Var;
    }

    @Override // ez5
    public final boolean k() {
        return true;
    }

    @Override // ez5
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        oz5 j = j();
        vb1 vb1Var = this.e;
        Throwable p = vb1Var.p(j);
        if (vb1Var.w()) {
            zq3 zq3Var = (zq3) vb1Var.d;
            long j2 = zq3.n;
            loop0: while (true) {
                Object objectVolatile = qx.a.getObjectVolatile(zq3Var, j2);
                hu5 hu5Var = qdc.b;
                if (ov5.a(objectVolatile, hu5Var)) {
                    do {
                        unsafe = qx.a;
                        if (unsafe.compareAndSwapObject(zq3Var, zq3.n, hu5Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(zq3Var, j2) == hu5Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = qx.a;
                        if (unsafe2.compareAndSwapObject(zq3Var, zq3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(zq3Var, j2) == objectVolatile);
                }
            }
        }
        vb1Var.m(p);
        if (vb1Var.w()) {
            return;
        }
        vb1Var.n();
    }
}
