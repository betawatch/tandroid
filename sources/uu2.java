// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class uu2 extends lu2 {
    public long d;
    public long e;
    public long f;

    public final vu2 u(yu2 yu2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        vu2 vu2Var = new vu2(s(), new LongSupplier() { // from class: tu2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(yu2Var, vu2Var);
        return vu2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
