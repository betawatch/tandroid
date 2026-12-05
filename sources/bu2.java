// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class bu2 extends rt2 {
    public long d;
    public long e;
    public long f;

    public final cu2 u(fu2 fu2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        cu2 cu2Var = new cu2(s(), new LongSupplier() { // from class: au2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(fu2Var, cu2Var);
        return cu2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
