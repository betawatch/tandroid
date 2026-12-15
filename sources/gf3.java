// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gf3 implements y7a {
    public final /* synthetic */ hf3 a;

    public gf3(hf3 hf3Var) {
        this.a = hf3Var;
    }

    @Override // y7a
    public final boolean d() {
        return true;
    }

    @Override // y7a
    public final boolean e() {
        return false;
    }

    @Override // y7a
    public final x7a f(long j) {
        hf3 hf3Var = this.a;
        long j2 = hf3Var.b;
        BigInteger valueOf = BigInteger.valueOf((hf3Var.d.i * j) / 1000000);
        long j3 = hf3Var.c;
        a8a a8aVar = new a8a(j, pmc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(hf3Var.f)).longValue() + j2) - 30000, hf3Var.b, j3 - 1));
        return new x7a(a8aVar, a8aVar);
    }

    @Override // y7a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
