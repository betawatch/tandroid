// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cx2 extends sw2 {
    public long d;
    public long e;
    public long f;

    public final dx2 u(gx2 gx2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        dx2 dx2Var = new dx2(s(), new LongSupplier() { // from class: bx2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(gx2Var, dx2Var);
        return dx2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
