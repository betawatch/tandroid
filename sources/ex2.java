// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ex2 extends uw2 {
    public long d;
    public long e;
    public long f;

    public final fx2 u(ix2 ix2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        fx2 fx2Var = new fx2(s(), new LongSupplier() { // from class: dx2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(ix2Var, fx2Var);
        return fx2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
