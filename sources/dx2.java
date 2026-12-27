// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dx2 extends lw2 {
    public int d;
    public et e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [cx2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [dx2, lw2] */
    public final ex2 u(zw2 zw2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        et etVar = this.e;
        if (etVar == null) {
            final long j2 = this.d;
            etVar = new LongSupplier(j2) { // from class: cx2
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
        ex2 ex2Var = new ex2(s, etVar, this.f, this.a);
        q(zw2Var, ex2Var);
        return ex2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
