// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gj2 extends t16 {
    public final jc1 e;

    public gj2(jc1 jc1Var) {
        this.e = jc1Var;
    }

    @Override // t16
    public final boolean k() {
        return true;
    }

    @Override // t16
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        d26 j = j();
        jc1 jc1Var = this.e;
        Throwable p = jc1Var.p(j);
        if (jc1Var.w()) {
            vr3 vr3Var = (vr3) jc1Var.d;
            long j2 = vr3.n;
            loop0: while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(vr3Var, j2);
                vk9 vk9Var = ohc.b;
                if (by5.a(objectVolatile, vk9Var)) {
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(vr3Var, vr3.n, vk9Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(vr3Var, j2) == vk9Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = cy.a;
                        if (unsafe2.compareAndSwapObject(vr3Var, vr3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(vr3Var, j2) == objectVolatile);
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
