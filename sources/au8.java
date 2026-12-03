// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class au8 extends c2 implements yf1, y9a {
    public final x11 e;

    public au8(jz2 jz2Var, x11 x11Var) {
        super(jz2Var, true);
        this.e = x11Var;
    }

    @Override // c2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        zke.a(this.d, th);
    }

    @Override // c2
    public final void Q(Object obj) {
        this.e.c(null, false);
    }

    public final void S(d43 d43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        x11 x11Var = this.e;
        x11Var.getClass();
        long j = x11.s;
        do {
            unsafe = qx.a;
            if (unsafe.compareAndSwapObject(x11Var, x11.s, (Object) null, d43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(x11Var, j) == null);
        while (true) {
            Object objectVolatile = qx.a.getObjectVolatile(x11Var, j);
            hu5 hu5Var = z11.q;
            if (objectVolatile != hu5Var) {
                if (objectVolatile == z11.r) {
                    jnb.g("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    u95.h(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            hu5 hu5Var2 = z11.r;
            do {
                unsafe2 = qx.a;
                if (unsafe2.compareAndSwapObject(x11Var, x11.s, hu5Var, hu5Var2)) {
                    d43Var.invoke(x11Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(x11Var, j) == hu5Var);
        }
    }

    @Override // y9a
    public final Object a(wy2 wy2Var, Object obj) {
        return this.e.a(wy2Var, obj);
    }

    @Override // oz5, az5, yf1
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new bz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // y9a
    public final Object d(Object obj) {
        return this.e.d(ffc.a);
    }

    @Override // oz5
    public final void j(CancellationException cancellationException) {
        CancellationException M = oz5.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
