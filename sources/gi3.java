// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gi3 implements iha {
    public final /* synthetic */ hi3 a;

    public gi3(hi3 hi3Var) {
        this.a = hi3Var;
    }

    @Override // iha
    public final boolean c() {
        return true;
    }

    @Override // iha
    public final boolean e() {
        return false;
    }

    @Override // iha
    public final hha f(long j) {
        hi3 hi3Var = this.a;
        long j2 = hi3Var.b;
        BigInteger valueOf = BigInteger.valueOf((hi3Var.d.i * j) / 1000000);
        long j3 = hi3Var.c;
        kha khaVar = new kha(j, ayc.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(hi3Var.f)).longValue() + j2) - 30000, hi3Var.b, j3 - 1));
        return new hha(khaVar, khaVar);
    }

    @Override // iha
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
