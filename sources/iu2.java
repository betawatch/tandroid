// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class iu2 extends qt2 {
    public int d;
    public rr e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [hu2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [iu2, qt2] */
    public final ju2 u(eu2 eu2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        rr rrVar = this.e;
        if (rrVar == null) {
            final long j2 = this.d;
            rrVar = new LongSupplier(j2) { // from class: hu2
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
        ju2 ju2Var = new ju2(s, rrVar, this.f, this.a);
        q(eu2Var, ju2Var);
        return ju2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
