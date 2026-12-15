// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nx8 extends c2 implements kg1, mda {
    public final i21 e;

    public nx8(d03 d03Var, i21 i21Var) {
        super(d03Var, true);
        this.e = i21Var;
    }

    @Override // c2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        qpe.a(this.d, th);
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
            yk9 yk9Var = k21.q;
            if (objectVolatile != yk9Var) {
                if (objectVolatile == k21.r) {
                    prb.b("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    g95.j(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            yk9 yk9Var2 = k21.r;
            do {
                unsafe2 = cy.a;
                if (unsafe2.compareAndSwapObject(i21Var, i21.s, yk9Var, yk9Var2)) {
                    z43Var.invoke(i21Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(i21Var, j) == yk9Var);
        }
    }

    @Override // mda
    public final Object a(qz2 qz2Var, Object obj) {
        return this.e.a(qz2Var, obj);
    }

    @Override // f26, r16
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new s16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // mda
    public final Object d(Object obj) {
        return this.e.d(mjc.a);
    }

    @Override // f26
    public final void j(CancellationException cancellationException) {
        CancellationException M = f26.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
