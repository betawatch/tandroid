// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class je3 implements s5a {
    public final /* synthetic */ ke3 a;

    public je3(ke3 ke3Var) {
        this.a = ke3Var;
    }

    @Override // s5a
    public final boolean c() {
        return true;
    }

    @Override // s5a
    public final boolean d() {
        return false;
    }

    @Override // s5a
    public final r5a e(long j) {
        ke3 ke3Var = this.a;
        long j2 = ke3Var.b;
        BigInteger valueOf = BigInteger.valueOf((ke3Var.d.i * j) / 1000000);
        long j3 = ke3Var.c;
        u5a u5aVar = new u5a(j, wjc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(ke3Var.f)).longValue() + j2) - 30000, ke3Var.b, j3 - 1));
        return new r5a(u5aVar, u5aVar);
    }

    @Override // s5a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
