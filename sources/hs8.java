// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hs8 extends c2 implements ze1, g8a {
    public final a11 e;

    public hs8(xx2 xx2Var, a11 a11Var) {
        super(xx2Var, true);
        this.e = a11Var;
    }

    @Override // c2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        tie.a(this.d, th);
    }

    @Override // c2
    public final void Q(Object obj) {
        this.e.c(null, false);
    }

    public final void S(q23 q23Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        a11 a11Var = this.e;
        a11Var.getClass();
        long j = a11.s;
        do {
            unsafe = ex.a;
            if (unsafe.compareAndSwapObject(a11Var, a11.s, (Object) null, q23Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(a11Var, j) == null);
        while (true) {
            Object objectVolatile = ex.a.getObjectVolatile(a11Var, j);
            sy5 sy5Var = c11.q;
            if (objectVolatile != sy5Var) {
                if (objectVolatile == c11.r) {
                    llb.g("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    d85.h(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            sy5 sy5Var2 = c11.r;
            do {
                unsafe2 = ex.a;
                if (unsafe2.compareAndSwapObject(a11Var, a11.s, sy5Var, sy5Var2)) {
                    q23Var.invoke(a11Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(a11Var, j) == sy5Var);
        }
    }

    @Override // g8a
    public final Object a(kx2 kx2Var, Object obj) {
        return this.e.a(kx2Var, obj);
    }

    @Override // wx5, ix5
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new jx5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // g8a
    public final Object d(Object obj) {
        return this.e.d(edc.a);
    }

    @Override // wx5
    public final void j(CancellationException cancellationException) {
        CancellationException M = wx5.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
