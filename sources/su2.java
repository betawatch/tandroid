// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class su2 extends au2 {
    public int d;
    public es e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [ru2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [au2, su2] */
    public final tu2 u(ou2 ou2Var) {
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
            esVar = new LongSupplier(j2) { // from class: ru2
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
        tu2 tu2Var = new tu2(s, esVar, this.f, this.a);
        q(ou2Var, tu2Var);
        return tu2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
