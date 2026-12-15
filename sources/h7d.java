// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class h7d implements g7d {
    public final eb4 a;
    public final fcc b;
    public final fx9 c;
    public final is4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public h7d(eb4 eb4Var, fcc fccVar, fx9 fx9Var, String str, int i) {
        this.a = eb4Var;
        this.b = fccVar;
        this.c = fx9Var;
        int i2 = fx9Var.a;
        int i3 = fx9Var.b;
        int i4 = (fx9Var.d * i2) / 8;
        int i5 = fx9Var.c;
        if (i5 != i4) {
            throw w68.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        hs4 hs4Var = new hs4();
        hs4Var.r = um7.n("audio/wav");
        hs4Var.s = um7.n(str);
        hs4Var.i = i7;
        hs4Var.j = i7;
        hs4Var.t = max;
        hs4Var.M = i2;
        int i8 = fx9Var.e;
        hs4Var.N = i8 == 0 ? -1 : i8 << 2;
        hs4Var.O = i3;
        hs4Var.P = i;
        this.d = new is4(hs4Var);
    }

    @Override // g7d
    public final boolean a(yd3 yd3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(yd3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        fx9 fx9Var = this.c;
        int i3 = fx9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = fx9Var.b;
            String str = pmc.a;
            long b0 = j3 + pmc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // g7d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // g7d
    public final void c(int i, long j) {
        k7d k7dVar = new k7d(this.c, 1, i, j);
        this.a.w0(k7dVar);
        is4 is4Var = this.d;
        fcc fccVar = this.b;
        fccVar.g(is4Var);
        fccVar.d(k7dVar.e);
    }
}
