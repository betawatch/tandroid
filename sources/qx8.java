// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qx8 extends c2 implements kg1, pda {
    public final i21 e;

    public qx8(d03 d03Var, i21 i21Var) {
        super(d03Var, true);
        this.e = i21Var;
    }

    @Override // c2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        upe.a(this.d, th);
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
            bl9 bl9Var = k21.q;
            if (objectVolatile != bl9Var) {
                if (objectVolatile == k21.r) {
                    vrb.b("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    j95.j(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            bl9 bl9Var2 = k21.r;
            do {
                unsafe2 = cy.a;
                if (unsafe2.compareAndSwapObject(i21Var, i21.s, bl9Var, bl9Var2)) {
                    z43Var.invoke(i21Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(i21Var, j) == bl9Var);
        }
    }

    @Override // pda
    public final Object a(qz2 qz2Var, Object obj) {
        return this.e.a(qz2Var, obj);
    }

    @Override // i26, u16
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new v16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // pda
    public final Object d(Object obj) {
        return this.e.d(qjc.a);
    }

    @Override // i26
    public final void j(CancellationException cancellationException) {
        CancellationException M = i26.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
