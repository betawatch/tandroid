// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gj2 extends y16 {
    public final jc1 e;

    public gj2(jc1 jc1Var) {
        this.e = jc1Var;
    }

    @Override // y16
    public final boolean k() {
        return true;
    }

    @Override // y16
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        i26 j = j();
        jc1 jc1Var = this.e;
        Throwable p = jc1Var.p(j);
        if (jc1Var.w()) {
            yr3 yr3Var = (yr3) jc1Var.d;
            long j2 = yr3.n;
            loop0: while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(yr3Var, j2);
                bl9 bl9Var = zhc.b;
                if (gy5.a(objectVolatile, bl9Var)) {
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(yr3Var, yr3.n, bl9Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(yr3Var, j2) == bl9Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = cy.a;
                        if (unsafe2.compareAndSwapObject(yr3Var, yr3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(yr3Var, j2) == objectVolatile);
                }
            }
        }
        jc1Var.m(p);
        if (jc1Var.w()) {
            return;
        }
        jc1Var.n();
    }
}
