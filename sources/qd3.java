// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qd3 implements t3a {
    public final /* synthetic */ rd3 a;

    public qd3(rd3 rd3Var) {
        this.a = rd3Var;
    }

    @Override // t3a
    public final boolean c() {
        return true;
    }

    @Override // t3a
    public final boolean d() {
        return false;
    }

    @Override // t3a
    public final s3a e(long j) {
        rd3 rd3Var = this.a;
        long j2 = rd3Var.b;
        BigInteger valueOf = BigInteger.valueOf((rd3Var.d.i * j) / 1000000);
        long j3 = rd3Var.c;
        v3a v3aVar = new v3a(j, jhc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(rd3Var.f)).longValue() + j2) - 30000, rd3Var.b, j3 - 1));
        return new s3a(v3aVar, v3aVar);
    }

    @Override // t3a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
