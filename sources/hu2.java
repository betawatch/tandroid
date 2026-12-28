// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class hu2 extends xt2 {
    public long d;
    public long e;
    public long f;

    public final iu2 u(bl2 bl2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        iu2 iu2Var = new iu2(s(), new LongSupplier() { // from class: gu2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(bl2Var, iu2Var);
        return iu2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
