// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class mx2 extends uw2 {
    public int d;
    public gt e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [lx2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [mx2, uw2] */
    public final nx2 u(ix2 ix2Var) {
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
            gtVar = new LongSupplier(j2) { // from class: lx2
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
        nx2 nx2Var = new nx2(s, gtVar, this.f, this.a);
        q(ix2Var, nx2Var);
        return nx2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
