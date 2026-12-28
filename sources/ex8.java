// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ex8 extends b2 implements og1, rca {
    public final s21 e;

    public ex8(hz2 hz2Var, s21 s21Var) {
        super(hz2Var, true);
        this.e = s21Var;
    }

    @Override // b2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        veh.a(this.d, th);
    }

    @Override // b2
    public final void Q(Object obj) {
        this.e.c(null, false);
    }

    public final void S(b43 b43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        s21 s21Var = this.e;
        s21Var.getClass();
        long j = s21.s;
        do {
            unsafe = ny.a;
            if (unsafe.compareAndSwapObject(s21Var, s21.s, (Object) null, b43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(s21Var, j) == null);
        while (true) {
            Object objectVolatile = ny.a.getObjectVolatile(s21Var, j);
            lv2 lv2Var = u21.q;
            if (objectVolatile != lv2Var) {
                if (objectVolatile == u21.r) {
                    vce.b("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    ua5.j(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            lv2 lv2Var2 = u21.r;
            do {
                unsafe2 = ny.a;
                if (unsafe2.compareAndSwapObject(s21Var, s21.s, lv2Var, lv2Var2)) {
                    b43Var.invoke(s21Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(s21Var, j) == lv2Var);
        }
    }

    @Override // rca
    public final Object a(uy2 uy2Var, Object obj) {
        return this.e.a(uy2Var, obj);
    }

    @Override // v26, h26
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new i26(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // rca
    public final Object d(Object obj) {
        return this.e.d(j4f.a);
    }

    @Override // v26
    public final void j(CancellationException cancellationException) {
        CancellationException M = v26.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
