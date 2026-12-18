// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class jw2 extends rv2 {
    public int d;
    public gs e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [iw2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [jw2, rv2] */
    public final kw2 u(fw2 fw2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        gs gsVar = this.e;
        if (gsVar == null) {
            final long j2 = this.d;
            gsVar = new LongSupplier(j2) { // from class: iw2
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
        kw2 kw2Var = new kw2(s, gsVar, this.f, this.a);
        q(fw2Var, kw2Var);
        return kw2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
