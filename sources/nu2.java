// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class nu2 extends vt2 {
    public int d;
    public xr e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [mu2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [nu2, vt2] */
    public final ou2 u(ju2 ju2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        xr xrVar = this.e;
        if (xrVar == null) {
            final long j2 = this.d;
            xrVar = new LongSupplier(j2) { // from class: mu2
                public final /* synthetic */ int a;

                {
                    this.a = (int) j2;
                }

                @Override // java.util.function.LongSupplier
                public final long getAsLong() {
                    return this.a;
                }
            };
        }
        ou2 ou2Var = new ou2(s, xrVar, this.f, this.a);
        q(ju2Var, ou2Var);
        return ou2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
