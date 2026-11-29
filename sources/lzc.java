// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lzc implements kzc {
    public final j94 a;
    public final y4c b;
    public final ar9 c;
    public final np4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public lzc(j94 j94Var, y4c y4cVar, ar9 ar9Var, String str, int i) {
        this.a = j94Var;
        this.b = y4cVar;
        this.c = ar9Var;
        int i2 = ar9Var.a;
        int i3 = ar9Var.b;
        int i4 = (ar9Var.d * i2) / 8;
        int i5 = ar9Var.c;
        if (i5 != i4) {
            throw q08.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        mp4 mp4Var = new mp4();
        mp4Var.r = hi7.n("audio/wav");
        mp4Var.s = hi7.n(str);
        mp4Var.i = i7;
        mp4Var.j = i7;
        mp4Var.t = max;
        mp4Var.M = i2;
        int i8 = ar9Var.e;
        mp4Var.N = i8 == 0 ? -1 : i8 << 2;
        mp4Var.O = i3;
        mp4Var.P = i;
        this.d = new np4(mp4Var);
    }

    @Override // kzc
    public final boolean a(kc3 kc3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(kc3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        ar9 ar9Var = this.c;
        int i3 = ar9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = ar9Var.b;
            String str = ifc.a;
            long b0 = j3 + ifc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // kzc
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // kzc
    public final void c(int i, long j) {
        ozc ozcVar = new ozc(this.c, 1, i, j);
        this.a.m0(ozcVar);
        np4 np4Var = this.d;
        y4c y4cVar = this.b;
        y4cVar.g(np4Var);
        y4cVar.d(ozcVar.e);
    }
}
