// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sq8 extends b2 implements uf1, x3a {
    public final c21 e;

    public sq8(uw2 uw2Var, c21 c21Var) {
        super(uw2Var, true);
        this.e = c21Var;
    }

    @Override // b2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        tqh.a(this.d, th);
    }

    @Override // b2
    public final void Q(Object obj) {
        this.e.c(null, false);
    }

    public final void S(k13 k13Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        c21 c21Var = this.e;
        c21Var.getClass();
        long j = c21.s;
        do {
            unsafe = iy.a;
            if (unsafe.compareAndSwapObject(c21Var, c21.s, (Object) null, k13Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(c21Var, j) == null);
        while (true) {
            Object objectVolatile = iy.a.getObjectVolatile(c21Var, j);
            za4 za4Var = e21.q;
            if (objectVolatile != za4Var) {
                if (objectVolatile == e21.r) {
                    fce.b("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    g65.k(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            za4 za4Var2 = e21.r;
            do {
                unsafe2 = iy.a;
                if (unsafe2.compareAndSwapObject(c21Var, c21.s, za4Var, za4Var2)) {
                    k13Var.invoke(c21Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(c21Var, j) == za4Var);
        }
    }

    @Override // x3a
    public final Object a(iw2 iw2Var, Object obj) {
        return this.e.a(iw2Var, obj);
    }

    @Override // jx5, vw5
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new ww5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // x3a
    public final Object d(Object obj) {
        return this.e.d(egf.a);
    }

    @Override // jx5
    public final void j(CancellationException cancellationException) {
        CancellationException M = jx5.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
