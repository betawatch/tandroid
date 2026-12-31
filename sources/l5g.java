// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l5g implements k5g {
    public final y94 a;
    public final m8f b;
    public final im2 c;
    public final qq4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public l5g(y94 y94Var, m8f m8fVar, im2 im2Var, String str, int i) {
        this.a = y94Var;
        this.b = m8fVar;
        this.c = im2Var;
        int i2 = im2Var.a;
        int i3 = im2Var.b;
        int i4 = (im2Var.d * i2) / 8;
        int i5 = im2Var.c;
        if (i5 != i4) {
            throw k48.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        pq4 pq4Var = new pq4();
        pq4Var.r = rj7.n("audio/wav");
        pq4Var.s = rj7.n(str);
        pq4Var.i = i7;
        pq4Var.j = i7;
        pq4Var.t = max;
        pq4Var.M = i2;
        int i8 = im2Var.f;
        pq4Var.N = i8 == 0 ? -1 : i8 << 2;
        pq4Var.O = i3;
        pq4Var.P = i;
        this.d = new qq4(pq4Var);
    }

    @Override // k5g
    public final boolean a(ec3 ec3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(ec3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        im2 im2Var = this.c;
        int i3 = im2Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = im2Var.b;
            String str = pjf.a;
            long g0 = j3 + pjf.g0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(g0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // k5g
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // k5g
    public final void c(int i, long j) {
        o5g o5gVar = new o5g(this.c, 1, i, j);
        this.a.S1(o5gVar);
        qq4 qq4Var = this.d;
        m8f m8fVar = this.b;
        m8fVar.g(qq4Var);
        m8fVar.d(o5gVar.e);
    }
}
