// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ju2 extends au2 {
    public long d;
    public long e;
    public long f;

    public final ku2 u(ou2 ou2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        ku2 ku2Var = new ku2(s(), new LongSupplier() { // from class: iu2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(ou2Var, ku2Var);
        return ku2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
