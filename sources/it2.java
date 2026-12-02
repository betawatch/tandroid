// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class it2 extends ys2 {
    public long d;
    public long e;
    public long f;

    public final jt2 u(mt2 mt2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        jt2 jt2Var = new jt2(s(), new LongSupplier() { // from class: ht2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(mt2Var, jt2Var);
        return jt2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
