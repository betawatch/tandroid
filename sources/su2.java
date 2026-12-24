// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class su2 extends ju2 {
    public long d;
    public long e;
    public long f;

    public final tu2 u(wu2 wu2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        tu2 tu2Var = new tu2(s(), new LongSupplier() { // from class: ru2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(wu2Var, tu2Var);
        return tu2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
