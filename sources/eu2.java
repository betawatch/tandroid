// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class eu2 extends vt2 {
    public long d;
    public long e;
    public long f;

    public final fu2 u(ju2 ju2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        fu2 fu2Var = new fu2(s(), new LongSupplier() { // from class: du2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(ju2Var, fu2Var);
        return fu2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
