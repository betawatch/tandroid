// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class nu2 extends yt2 {
    public int d;
    public rs e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [mu2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [nu2, yt2] */
    public final ou2 u(cl2 cl2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        rs rsVar = this.e;
        if (rsVar == null) {
            final long j2 = this.d;
            rsVar = new LongSupplier(j2) { // from class: mu2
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
        ou2 ou2Var = new ou2(s, rsVar, this.f, this.a);
        q(cl2Var, ou2Var);
        return ou2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
