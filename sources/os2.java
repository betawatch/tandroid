// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class os2 extends es2 {
    public long d;
    public long e;
    public long f;

    public final ps2 u(ss2 ss2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        ps2 ps2Var = new ps2(s(), new LongSupplier() { // from class: ns2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(ss2Var, ps2Var);
        return ps2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
