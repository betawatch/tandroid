// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class mu2 extends xt2 {
    public int d;
    public rs e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [lu2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [mu2, xt2] */
    public final nu2 u(bl2 bl2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        rs rsVar = this.e;
        if (rsVar == null) {
            final long j2 = this.d;
            rsVar = new LongSupplier(j2) { // from class: lu2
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
        nu2 nu2Var = new nu2(s, rsVar, this.f, this.a);
        q(bl2Var, nu2Var);
        return nu2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
