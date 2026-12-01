// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kt8 extends c2 implements lf1, j9a {
    public final l11 e;

    public kt8(qy2 qy2Var, l11 l11Var) {
        super(qy2Var, true);
        this.e = l11Var;
    }

    @Override // c2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        ake.a(this.d, th);
    }

    @Override // c2
    public final void Q(Object obj) {
        this.e.c(null, false);
    }

    public final void S(k33 k33Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        l11 l11Var = this.e;
        l11Var.getClass();
        long j = l11.s;
        do {
            unsafe = dx.a;
            if (unsafe.compareAndSwapObject(l11Var, l11.s, (Object) null, k33Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(l11Var, j) == null);
        while (true) {
            Object objectVolatile = dx.a.getObjectVolatile(l11Var, j);
            yd3 yd3Var = n11.q;
            if (objectVolatile != yd3Var) {
                if (objectVolatile == n11.r) {
                    qmb.g("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    b95.h(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            yd3 yd3Var2 = n11.r;
            do {
                unsafe2 = dx.a;
                if (unsafe2.compareAndSwapObject(l11Var, l11.s, yd3Var, yd3Var2)) {
                    k33Var.invoke(l11Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(l11Var, j) == yd3Var);
        }
    }

    @Override // j9a
    public final Object a(dy2 dy2Var, Object obj) {
        return this.e.a(dy2Var, obj);
    }

    @Override // vy5, hy5
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new iy5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // j9a
    public final Object d(Object obj) {
        return this.e.d(jec.a);
    }

    @Override // vy5
    public final void j(CancellationException cancellationException) {
        CancellationException M = vy5.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
