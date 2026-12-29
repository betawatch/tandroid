// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ef3 implements b9a {
    public final /* synthetic */ ff3 a;

    public ef3(ff3 ff3Var) {
        this.a = ff3Var;
    }

    @Override // b9a
    public final boolean d() {
        return true;
    }

    @Override // b9a
    public final boolean e() {
        return false;
    }

    @Override // b9a
    public final a9a f(long j) {
        ff3 ff3Var = this.a;
        long j2 = ff3Var.b;
        BigInteger valueOf = BigInteger.valueOf((ff3Var.d.i * j) / 1000000);
        long j3 = ff3Var.c;
        d9a d9aVar = new d9a(j, lbf.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(ff3Var.f)).longValue() + j2) - 30000, ff3Var.b, j3 - 1));
        return new a9a(d9aVar, d9aVar);
    }

    @Override // b9a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
