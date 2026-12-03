// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class je3 implements j4a {
    public final /* synthetic */ ke3 a;

    public je3(ke3 ke3Var) {
        this.a = ke3Var;
    }

    @Override // j4a
    public final boolean c() {
        return true;
    }

    @Override // j4a
    public final boolean d() {
        return false;
    }

    @Override // j4a
    public final i4a e(long j) {
        ke3 ke3Var = this.a;
        long j2 = ke3Var.b;
        BigInteger valueOf = BigInteger.valueOf((ke3Var.d.i * j) / 1000000);
        long j3 = ke3Var.c;
        l4a l4aVar = new l4a(j, gic.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(ke3Var.f)).longValue() + j2) - 30000, ke3Var.b, j3 - 1));
        return new i4a(l4aVar, l4aVar);
    }

    @Override // j4a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
