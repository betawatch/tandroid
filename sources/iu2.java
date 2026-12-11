// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class iu2 extends zt2 {
    public long d;
    public long e;
    public long f;

    public final ju2 u(nu2 nu2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        ju2 ju2Var = new ju2(s(), new LongSupplier() { // from class: hu2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(nu2Var, ju2Var);
        return ju2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
