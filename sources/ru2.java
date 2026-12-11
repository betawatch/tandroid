// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ru2 extends zt2 {
    public int d;
    public es e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [qu2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ru2, zt2] */
    public final su2 u(nu2 nu2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        es esVar = this.e;
        if (esVar == null) {
            final long j2 = this.d;
            esVar = new LongSupplier(j2) { // from class: qu2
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
        su2 su2Var = new su2(s, esVar, this.f, this.a);
        q(nu2Var, su2Var);
        return su2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
