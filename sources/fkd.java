// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fkd implements ekd {
    public final vf4 a;
    public final vmc b;
    public final sq2 c;
    public final ix4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public fkd(vf4 vf4Var, vmc vmcVar, sq2 sq2Var, String str, int i) {
        this.a = vf4Var;
        this.b = vmcVar;
        this.c = sq2Var;
        int i2 = sq2Var.a;
        int i3 = sq2Var.b;
        int i4 = (sq2Var.d * i2) / 8;
        int i5 = sq2Var.c;
        if (i5 != i4) {
            throw bf8.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        hx4 hx4Var = new hx4();
        hx4Var.r = zt7.n("audio/wav");
        hx4Var.s = zt7.n(str);
        hx4Var.i = i7;
        hx4Var.j = i7;
        hx4Var.t = max;
        hx4Var.M = i2;
        int i8 = sq2Var.f;
        hx4Var.N = i8 == 0 ? -1 : i8 << 2;
        hx4Var.O = i3;
        hx4Var.P = i;
        this.d = new ix4(hx4Var);
    }

    @Override // ekd
    public final boolean a(xg3 xg3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(xg3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        sq2 sq2Var = this.c;
        int i3 = sq2Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = sq2Var.b;
            String str = ayc.a;
            long g0 = j3 + ayc.g0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(g0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // ekd
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // ekd
    public final void c(int i, long j) {
        ikd ikdVar = new ikd(this.c, 1, i, j);
        this.a.A1(ikdVar);
        ix4 ix4Var = this.d;
        vmc vmcVar = this.b;
        vmcVar.g(ix4Var);
        vmcVar.d(ikdVar.e);
    }
}
