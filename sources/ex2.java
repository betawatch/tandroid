// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ex2 extends mw2 {
    public int d;
    public et e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [dx2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ex2, mw2] */
    public final fx2 u(ax2 ax2Var) {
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
            etVar = new LongSupplier(j2) { // from class: dx2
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
        fx2 fx2Var = new fx2(s, etVar, this.f, this.a);
        q(ax2Var, fx2Var);
        return fx2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
