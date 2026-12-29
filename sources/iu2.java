// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class iu2 extends yt2 {
    public long d;
    public long e;
    public long f;

    public final ju2 u(cl2 cl2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        ju2 ju2Var = new ju2(s(), new LongSupplier() { // from class: hu2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(cl2Var, ju2Var);
        return ju2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
