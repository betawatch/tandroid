// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class au2 extends qt2 {
    public long d;
    public long e;
    public long f;

    public final bu2 u(eu2 eu2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        bu2 bu2Var = new bu2(s(), new LongSupplier() { // from class: zt2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(eu2Var, bu2Var);
        return bu2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
