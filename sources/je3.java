// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class je3 implements k4a {
    public final /* synthetic */ ke3 a;

    public je3(ke3 ke3Var) {
        this.a = ke3Var;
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
        ke3 ke3Var = this.a;
        long j2 = ke3Var.b;
        BigInteger valueOf = BigInteger.valueOf((ke3Var.d.i * j) / 1000000);
        long j3 = ke3Var.c;
        m4a m4aVar = new m4a(j, hic.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(ke3Var.f)).longValue() + j2) - 30000, ke3Var.b, j3 - 1));
        return new j4a(m4aVar, m4aVar);
    }

    @Override // k4a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
