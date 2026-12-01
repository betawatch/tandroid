// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
