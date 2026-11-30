// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ps2 extends fs2 {
    public long d;
    public long e;
    public long f;

    public final qs2 u(ts2 ts2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        qs2 qs2Var = new qs2(s(), new LongSupplier() { // from class: os2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(ts2Var, qs2Var);
        return qs2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
