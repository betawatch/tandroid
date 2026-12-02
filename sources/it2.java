// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
