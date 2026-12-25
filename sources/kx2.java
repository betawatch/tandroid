// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class kx2 extends sw2 {
    public int d;
    public gt e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [jx2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [kx2, sw2] */
    public final lx2 u(gx2 gx2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        gt gtVar = this.e;
        if (gtVar == null) {
            final long j2 = this.d;
            gtVar = new LongSupplier(j2) { // from class: jx2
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
        lx2 lx2Var = new lx2(s, gtVar, this.f, this.a);
        q(gx2Var, lx2Var);
        return lx2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
