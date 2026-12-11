// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c5d implements b5d {
    public final na4 a;
    public final dac b;
    public final uv9 c;
    public final sr4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public c5d(na4 na4Var, dac dacVar, uv9 uv9Var, String str, int i) {
        this.a = na4Var;
        this.b = dacVar;
        this.c = uv9Var;
        int i2 = uv9Var.a;
        int i3 = uv9Var.b;
        int i4 = (uv9Var.d * i2) / 8;
        int i5 = uv9Var.c;
        if (i5 != i4) {
            throw r58.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        rr4 rr4Var = new rr4();
        rr4Var.r = tl7.n("audio/wav");
        rr4Var.s = tl7.n(str);
        rr4Var.i = i7;
        rr4Var.j = i7;
        rr4Var.t = max;
        rr4Var.M = i2;
        int i8 = uv9Var.e;
        rr4Var.N = i8 == 0 ? -1 : i8 << 2;
        rr4Var.O = i3;
        rr4Var.P = i;
        this.d = new sr4(rr4Var);
    }

    @Override // b5d
    public final boolean a(kd3 kd3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(kd3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        uv9 uv9Var = this.c;
        int i3 = uv9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = uv9Var.b;
            String str = nkc.a;
            long b0 = j3 + nkc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // b5d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // b5d
    public final void c(int i, long j) {
        f5d f5dVar = new f5d(this.c, 1, i, j);
        this.a.Q0(f5dVar);
        sr4 sr4Var = this.d;
        dac dacVar = this.b;
        dacVar.g(sr4Var);
        dacVar.d(f5dVar.e);
    }
}
