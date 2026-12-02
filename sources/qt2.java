// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class qt2 extends ys2 {
    public int d;
    public er e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [pt2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [qt2, ys2] */
    public final rt2 u(mt2 mt2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        er erVar = this.e;
        if (erVar == null) {
            final long j2 = this.d;
            erVar = new LongSupplier(j2) { // from class: pt2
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
        rt2 rt2Var = new rt2(s, erVar, this.f, this.a);
        q(mt2Var, rt2Var);
        return rt2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
