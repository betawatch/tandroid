// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a2f implements bga {
    public final jq2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public a2f(jq2 jq2Var, int i, long j, long j2) {
        this.a = jq2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / jq2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // bga
    public final boolean c() {
        return true;
    }

    @Override // bga
    public final boolean d() {
        return false;
    }

    @Override // bga
    public final aga e(long j) {
        jq2 jq2Var = this.a;
        long j2 = this.d - 1;
        long k = ufe.k((jq2Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = jq2Var.c;
        long j3 = this.c;
        long i2 = i(k);
        dga dgaVar = new dga(i2, (i * k) + j3);
        if (i2 >= j || k == j2) {
            return new aga(dgaVar, dgaVar);
        }
        long j4 = k + 1;
        return new aga(dgaVar, new dga(i(j4), (i * j4) + j3));
    }

    @Override // bga
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = ufe.a;
        return ufe.g0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
