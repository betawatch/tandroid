// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uhd implements sfa {
    public final qp2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public uhd(qp2 qp2Var, int i, long j, long j2) {
        this.a = qp2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / qp2Var.c;
        this.d = j3;
        this.e = i(j3);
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
        qp2 qp2Var = this.a;
        long j2 = this.d - 1;
        long k = ovc.k((qp2Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = qp2Var.c;
        long j3 = this.c;
        long i2 = i(k);
        ufa ufaVar = new ufa(i2, (i * k) + j3);
        if (i2 >= j || k == j2) {
            return new rfa(ufaVar, ufaVar);
        }
        long j4 = k + 1;
        return new rfa(ufaVar, new ufa(i(j4), (i * j4) + j3));
    }

    @Override // sfa
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = ovc.a;
        return ovc.g0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
