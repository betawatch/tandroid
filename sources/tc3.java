// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tc3 implements k1a {
    public final /* synthetic */ uc3 a;

    public tc3(uc3 uc3Var) {
        this.a = uc3Var;
    }

    @Override // k1a
    public final boolean c() {
        return true;
    }

    @Override // k1a
    public final boolean d() {
        return false;
    }

    @Override // k1a
    public final j1a e(long j) {
        uc3 uc3Var = this.a;
        long j2 = uc3Var.b;
        BigInteger valueOf = BigInteger.valueOf((uc3Var.d.i * j) / 1000000);
        long j3 = uc3Var.c;
        m1a m1aVar = new m1a(j, xec.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(uc3Var.f)).longValue() + j2) - 30000, uc3Var.b, j3 - 1));
        return new j1a(m1aVar, m1aVar);
    }

    @Override // k1a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
