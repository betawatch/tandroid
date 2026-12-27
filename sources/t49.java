// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t49 extends b2 implements vh1, tla {
    public final t31 e;

    public t49(b23 b23Var, t31 t31Var) {
        super(b23Var, true);
        this.e = t31Var;
    }

    @Override // b2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        qlg.a(this.d, th);
    }

    @Override // b2
    public final void Q(Object obj) {
        this.e.c(null, false);
    }

    public final void S(y63 y63Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        t31 t31Var = this.e;
        t31Var.getClass();
        long j = t31.s;
        do {
            unsafe = cz.a;
            if (unsafe.compareAndSwapObject(t31Var, t31.s, (Object) null, y63Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(t31Var, j) == null);
        while (true) {
            Object objectVolatile = cz.a.getObjectVolatile(t31Var, j);
            cy2 cy2Var = v31.q;
            if (objectVolatile != cy2Var) {
                if (objectVolatile == v31.r) {
                    ujd.b("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    we5.j(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            cy2 cy2Var2 = v31.r;
            do {
                unsafe2 = cz.a;
                if (unsafe2.compareAndSwapObject(t31Var, t31.s, cy2Var, cy2Var2)) {
                    y63Var.invoke(t31Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(t31Var, j) == cy2Var);
        }
    }

    @Override // tla
    public final Object a(o13 o13Var, Object obj) {
        return this.e.a(o13Var, obj);
    }

    @Override // l86, x76
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new y76(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // tla
    public final Object d(Object obj) {
        return this.e.d(fce.a);
    }

    @Override // l86
    public final void j(CancellationException cancellationException) {
        CancellationException M = l86.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
