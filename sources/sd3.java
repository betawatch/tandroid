// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sd3 implements s1a {
    public final /* synthetic */ td3 a;

    public sd3(td3 td3Var) {
        this.a = td3Var;
    }

    @Override // s1a
    public final boolean c() {
        return true;
    }

    @Override // s1a
    public final boolean d() {
        return false;
    }

    @Override // s1a
    public final r1a e(long j) {
        td3 td3Var = this.a;
        long j2 = td3Var.b;
        BigInteger valueOf = BigInteger.valueOf((td3Var.d.i * j) / 1000000);
        long j3 = td3Var.c;
        u1a u1aVar = new u1a(j, ifc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(td3Var.f)).longValue() + j2) - 30000, td3Var.b, j3 - 1));
        return new r1a(u1aVar, u1aVar);
    }

    @Override // s1a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
