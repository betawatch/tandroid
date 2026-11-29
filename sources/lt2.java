// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lt2 extends bt2 {
    public long d;
    public long e;
    public long f;

    public final mt2 u(pt2 pt2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        mt2 mt2Var = new mt2(s(), new LongSupplier() { // from class: kt2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(pt2Var, mt2Var);
        return mt2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
