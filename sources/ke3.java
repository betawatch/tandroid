// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ke3 implements k4a {
    public final /* synthetic */ le3 a;

    public ke3(le3 le3Var) {
        this.a = le3Var;
    }

    @Override // k4a
    public final boolean c() {
        return true;
    }

    @Override // k4a
    public final boolean d() {
        return false;
    }

    @Override // k4a
    public final j4a e(long j) {
        le3 le3Var = this.a;
        long j2 = le3Var.b;
        BigInteger valueOf = BigInteger.valueOf((le3Var.d.i * j) / 1000000);
        long j3 = le3Var.c;
        m4a m4aVar = new m4a(j, hic.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(le3Var.f)).longValue() + j2) - 30000, le3Var.b, j3 - 1));
        return new j4a(m4aVar, m4aVar);
    }

    @Override // k4a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
