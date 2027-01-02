// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class bs2 extends mr2 {
    public int d;
    public ts e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [as2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [bs2, mr2] */
    public final cs2 u(qg2 qg2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        ts tsVar = this.e;
        if (tsVar == null) {
            final long j2 = this.d;
            tsVar = new LongSupplier(j2) { // from class: as2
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
        cs2 cs2Var = new cs2(s, tsVar, this.f, this.a);
        q(qg2Var, cs2Var);
        return cs2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
