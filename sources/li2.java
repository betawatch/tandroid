// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class li2 extends fz5 {
    public final vb1 e;

    public li2(vb1 vb1Var) {
        this.e = vb1Var;
    }

    @Override // fz5
    public final boolean k() {
        return true;
    }

    @Override // fz5
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        pz5 j = j();
        vb1 vb1Var = this.e;
        Throwable p = vb1Var.p(j);
        if (vb1Var.w()) {
            zq3 zq3Var = (zq3) vb1Var.d;
            long j2 = zq3.n;
            loop0: while (true) {
                Object objectVolatile = qx.a.getObjectVolatile(zq3Var, j2);
                iu5 iu5Var = rdc.b;
                if (pv5.a(objectVolatile, iu5Var)) {
                    do {
                        unsafe = qx.a;
                        if (unsafe.compareAndSwapObject(zq3Var, zq3.n, iu5Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(zq3Var, j2) == iu5Var);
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
