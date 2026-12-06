// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pe3 implements c6a {
    public final /* synthetic */ qe3 a;

    public pe3(qe3 qe3Var) {
        this.a = qe3Var;
    }

    @Override // c6a
    public final boolean c() {
        return true;
    }

    @Override // c6a
    public final boolean d() {
        return false;
    }

    @Override // c6a
    public final b6a f(long j) {
        qe3 qe3Var = this.a;
        long j2 = qe3Var.b;
        BigInteger valueOf = BigInteger.valueOf((qe3Var.d.i * j) / 1000000);
        long j3 = qe3Var.c;
        e6a e6aVar = new e6a(j, dkc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(qe3Var.f)).longValue() + j2) - 30000, qe3Var.b, j3 - 1));
        return new b6a(e6aVar, e6aVar);
    }

    @Override // c6a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
