// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class di2 extends ex5 {
    public final xb1 e;

    public di2(xb1 xb1Var) {
        this.e = xb1Var;
    }

    @Override // ex5
    public final boolean k() {
        return true;
    }

    @Override // ex5
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        ox5 j = j();
        xb1 xb1Var = this.e;
        Throwable p = xb1Var.p(j);
        if (xb1Var.w()) {
            fq3 fq3Var = (fq3) xb1Var.d;
            long j2 = fq3.n;
            loop0: while (true) {
                Object objectVolatile = fy.a.getObjectVolatile(fq3Var, j2);
                ky5 ky5Var = tac.b;
                if (pt5.a(objectVolatile, ky5Var)) {
                    do {
                        unsafe = fy.a;
                        if (unsafe.compareAndSwapObject(fq3Var, fq3.n, ky5Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(fq3Var, j2) == ky5Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = fy.a;
                        if (unsafe2.compareAndSwapObject(fq3Var, fq3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(fq3Var, j2) == objectVolatile);
                }
            }
        }
        xb1Var.m(p);
        if (xb1Var.w()) {
            return;
        }
        xb1Var.n();
    }
}
