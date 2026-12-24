// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qad implements pad {
    public final bb4 a;
    public final wec b;
    public final cz9 c;
    public final is4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public qad(bb4 bb4Var, wec wecVar, cz9 cz9Var, String str, int i) {
        this.a = bb4Var;
        this.b = wecVar;
        this.c = cz9Var;
        int i2 = cz9Var.a;
        int i3 = cz9Var.b;
        int i4 = (cz9Var.d * i2) / 8;
        int i5 = cz9Var.c;
        if (i5 != i4) {
            throw p88.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        hs4 hs4Var = new hs4();
        hs4Var.r = yn7.n("audio/wav");
        hs4Var.s = yn7.n(str);
        hs4Var.i = i7;
        hs4Var.j = i7;
        hs4Var.t = max;
        hs4Var.M = i2;
        int i8 = cz9Var.e;
        hs4Var.N = i8 == 0 ? -1 : i8 << 2;
        hs4Var.O = i3;
        hs4Var.P = i;
        this.d = new is4(hs4Var);
    }

    @Override // pad
    public final boolean a(sd3 sd3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(sd3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        cz9 cz9Var = this.c;
        int i3 = cz9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = cz9Var.b;
            String str = spc.a;
            long b0 = j3 + spc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // pad
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // pad
    public final void c(int i, long j) {
        tad tadVar = new tad(this.c, 1, i, j);
        this.a.u0(tadVar);
        is4 is4Var = this.d;
        wec wecVar = this.b;
        wecVar.g(is4Var);
        wecVar.d(tadVar.e);
    }
}
