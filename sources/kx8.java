// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class kx8 extends c2 implements kg1, jda {
    public final i21 e;

    public kx8(d03 d03Var, i21 i21Var) {
        super(d03Var, true);
        this.e = i21Var;
    }

    @Override // c2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        gpe.a(this.d, th);
    }

    @Override // c2
    public final void Q(Object obj) {
        this.e.c(null, false);
    }

    public final void S(z43 z43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        i21 i21Var = this.e;
        i21Var.getClass();
        long j = i21.s;
        do {
            unsafe = cy.a;
            if (unsafe.compareAndSwapObject(i21Var, i21.s, (Object) null, z43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(i21Var, j) == null);
        while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(i21Var, j);
            vk9 vk9Var = k21.q;
            if (objectVolatile != vk9Var) {
                if (objectVolatile == k21.r) {
                    irb.b("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    e95.j(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            vk9 vk9Var2 = k21.r;
            do {
                unsafe2 = cy.a;
                if (unsafe2.compareAndSwapObject(i21Var, i21.s, vk9Var, vk9Var2)) {
                    z43Var.invoke(i21Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(i21Var, j) == vk9Var);
        }
    }

    @Override // jda
    public final Object a(qz2 qz2Var, Object obj) {
        return this.e.a(qz2Var, obj);
    }

    @Override // d26, p16
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new q16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // jda
    public final Object d(Object obj) {
        return this.e.d(fjc.a);
    }

    @Override // d26
    public final void j(CancellationException cancellationException) {
        CancellationException M = d26.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
