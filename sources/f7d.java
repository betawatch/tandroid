// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class f7d implements e7d {
    public final db4 a;
    public final dcc b;
    public final ex9 c;
    public final hs4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public f7d(db4 db4Var, dcc dccVar, ex9 ex9Var, String str, int i) {
        this.a = db4Var;
        this.b = dccVar;
        this.c = ex9Var;
        int i2 = ex9Var.a;
        int i3 = ex9Var.b;
        int i4 = (ex9Var.d * i2) / 8;
        int i5 = ex9Var.c;
        if (i5 != i4) {
            throw v68.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        gs4 gs4Var = new gs4();
        gs4Var.r = tm7.n("audio/wav");
        gs4Var.s = tm7.n(str);
        gs4Var.i = i7;
        gs4Var.j = i7;
        gs4Var.t = max;
        gs4Var.M = i2;
        int i8 = ex9Var.e;
        gs4Var.N = i8 == 0 ? -1 : i8 << 2;
        gs4Var.O = i3;
        gs4Var.P = i;
        this.d = new hs4(gs4Var);
    }

    @Override // e7d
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
        ex9 ex9Var = this.c;
        int i3 = ex9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = ex9Var.b;
            String str = nmc.a;
            long b0 = j3 + nmc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // e7d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // e7d
    public final void c(int i, long j) {
        i7d i7dVar = new i7d(this.c, 1, i, j);
        this.a.w0(i7dVar);
        hs4 hs4Var = this.d;
        dcc dccVar = this.b;
        dccVar.g(hs4Var);
        dccVar.d(i7dVar.e);
    }
}
