// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class m3f implements l3f {
    public final of4 a;
    public final z5e b;
    public final kq2 c;
    public final cx4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public m3f(of4 of4Var, z5e z5eVar, kq2 kq2Var, String str, int i) {
        this.a = of4Var;
        this.b = z5eVar;
        this.c = kq2Var;
        int i2 = kq2Var.a;
        int i3 = kq2Var.b;
        int i4 = (kq2Var.d * i2) / 8;
        int i5 = kq2Var.c;
        if (i5 != i4) {
            throw we8.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        bx4 bx4Var = new bx4();
        bx4Var.r = vt7.n("audio/wav");
        bx4Var.s = vt7.n(str);
        bx4Var.i = i7;
        bx4Var.j = i7;
        bx4Var.t = max;
        bx4Var.M = i2;
        int i8 = kq2Var.f;
        bx4Var.N = i8 == 0 ? -1 : i8 << 2;
        bx4Var.O = i3;
        bx4Var.P = i;
        this.d = new cx4(bx4Var);
    }

    @Override // l3f
    public final boolean a(pg3 pg3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(pg3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        kq2 kq2Var = this.c;
        int i3 = kq2Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = kq2Var.b;
            String str = ghe.a;
            long g0 = j3 + ghe.g0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(g0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // l3f
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // l3f
    public final void c(int i, long j) {
        p3f p3fVar = new p3f(this.c, 1, i, j);
        this.a.F0(p3fVar);
        cx4 cx4Var = this.d;
        z5e z5eVar = this.b;
        z5eVar.g(cx4Var);
        z5eVar.d(p3fVar.e);
    }
}
