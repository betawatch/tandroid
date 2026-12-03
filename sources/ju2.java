// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class ju2 extends rt2 {
    public int d;
    public sr e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [iu2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ju2, rt2] */
    public final ku2 u(fu2 fu2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        sr srVar = this.e;
        if (srVar == null) {
            final long j2 = this.d;
            srVar = new LongSupplier(j2) { // from class: iu2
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
        ku2 ku2Var = new ku2(s, srVar, this.f, this.a);
        q(fu2Var, ku2Var);
        return ku2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
