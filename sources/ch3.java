// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ch3 implements sfa {
    public final /* synthetic */ dh3 a;

    public ch3(dh3 dh3Var) {
        this.a = dh3Var;
    }

    @Override // sfa
    public final boolean c() {
        return true;
    }

    @Override // sfa
    public final boolean e() {
        return false;
    }

    @Override // sfa
    public final rfa f(long j) {
        dh3 dh3Var = this.a;
        long j2 = dh3Var.b;
        BigInteger valueOf = BigInteger.valueOf((dh3Var.d.i * j) / 1000000);
        long j3 = dh3Var.c;
        ufa ufaVar = new ufa(j, ovc.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(dh3Var.f)).longValue() + j2) - 30000, dh3Var.b, j3 - 1));
        return new rfa(ufaVar, ufaVar);
    }

    @Override // sfa
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
