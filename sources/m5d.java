// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class m5d implements l5d {
    public final oa4 a;
    public final jac b;
    public final ew9 c;
    public final ur4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public m5d(oa4 oa4Var, jac jacVar, ew9 ew9Var, String str, int i) {
        this.a = oa4Var;
        this.b = jacVar;
        this.c = ew9Var;
        int i2 = ew9Var.a;
        int i3 = ew9Var.b;
        int i4 = (ew9Var.d * i2) / 8;
        int i5 = ew9Var.c;
        if (i5 != i4) {
            throw c68.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        tr4 tr4Var = new tr4();
        tr4Var.r = gm7.n("audio/wav");
        tr4Var.s = gm7.n(str);
        tr4Var.i = i7;
        tr4Var.j = i7;
        tr4Var.t = max;
        tr4Var.M = i2;
        int i8 = ew9Var.e;
        tr4Var.N = i8 == 0 ? -1 : i8 << 2;
        tr4Var.O = i3;
        tr4Var.P = i;
        this.d = new ur4(tr4Var);
    }

    @Override // l5d
    public final boolean a(md3 md3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(md3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        ew9 ew9Var = this.c;
        int i3 = ew9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = ew9Var.b;
            String str = wkc.a;
            long b0 = j3 + wkc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // l5d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // l5d
    public final void c(int i, long j) {
        p5d p5dVar = new p5d(this.c, 1, i, j);
        this.a.x0(p5dVar);
        ur4 ur4Var = this.d;
        jac jacVar = this.b;
        jacVar.g(ur4Var);
        jacVar.d(p5dVar.e);
    }
}
