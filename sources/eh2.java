// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class eh2 extends jw5 {
    public final xa1 e;

    public eh2(xa1 xa1Var) {
        this.e = xa1Var;
    }

    @Override // jw5
    public final boolean k() {
        return true;
    }

    @Override // jw5
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        tw5 j = j();
        xa1 xa1Var = this.e;
        Throwable p = xa1Var.p(j);
        if (xa1Var.w()) {
            ip3 ip3Var = (ip3) xa1Var.d;
            long j2 = ip3.n;
            loop0: while (true) {
                Object objectVolatile = ex.a.getObjectVolatile(ip3Var, j2);
                px5 px5Var = iac.b;
                if (us5.a(objectVolatile, px5Var)) {
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(ip3Var, ip3.n, px5Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(ip3Var, j2) == px5Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = ex.a;
                        if (unsafe2.compareAndSwapObject(ip3Var, ip3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(ip3Var, j2) == objectVolatile);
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
