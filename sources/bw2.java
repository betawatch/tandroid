// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class bw2 extends rv2 {
    public long d;
    public long e;
    public long f;

    public final cw2 u(fw2 fw2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        cw2 cw2Var = new cw2(s(), new LongSupplier() { // from class: aw2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(fw2Var, cw2Var);
        return cw2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
