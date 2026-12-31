// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ss2 extends is2 {
    public long d;
    public long e;
    public long f;

    public final ts2 u(oh2 oh2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        ts2 ts2Var = new ts2(s(), new LongSupplier() { // from class: rs2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(oh2Var, ts2Var);
        return ts2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
