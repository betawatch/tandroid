// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qd3 implements u3a {
    public final /* synthetic */ rd3 a;

    public qd3(rd3 rd3Var) {
        this.a = rd3Var;
    }

    @Override // u3a
    public final boolean c() {
        return true;
    }

    @Override // u3a
    public final boolean d() {
        return false;
    }

    @Override // u3a
    public final t3a e(long j) {
        rd3 rd3Var = this.a;
        long j2 = rd3Var.b;
        BigInteger valueOf = BigInteger.valueOf((rd3Var.d.i * j) / 1000000);
        long j3 = rd3Var.c;
        w3a w3aVar = new w3a(j, mhc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(rd3Var.f)).longValue() + j2) - 30000, rd3Var.b, j3 - 1));
        return new t3a(w3aVar, w3aVar);
    }

    @Override // u3a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
