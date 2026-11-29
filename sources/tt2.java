// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class tt2 extends bt2 {
    public int d;
    public fs e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [st2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [bt2, tt2] */
    public final ut2 u(pt2 pt2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        fs fsVar = this.e;
        if (fsVar == null) {
            final long j2 = this.d;
            fsVar = new LongSupplier(j2) { // from class: st2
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
        ut2 ut2Var = new ut2(s, fsVar, this.f, this.a);
        q(pt2Var, ut2Var);
        return ut2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
