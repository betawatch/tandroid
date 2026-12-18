// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rhd implements qhd {
    public final re4 a;
    public final rkc b;
    public final qp2 c;
    public final ew4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public rhd(re4 re4Var, rkc rkcVar, qp2 qp2Var, String str, int i) {
        this.a = re4Var;
        this.b = rkcVar;
        this.c = qp2Var;
        int i2 = qp2Var.a;
        int i3 = qp2Var.b;
        int i4 = (qp2Var.d * i2) / 8;
        int i5 = qp2Var.c;
        if (i5 != i4) {
            throw md8.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        dw4 dw4Var = new dw4();
        dw4Var.r = ns7.n("audio/wav");
        dw4Var.s = ns7.n(str);
        dw4Var.i = i7;
        dw4Var.j = i7;
        dw4Var.t = max;
        dw4Var.M = i2;
        int i8 = qp2Var.f;
        dw4Var.N = i8 == 0 ? -1 : i8 << 2;
        dw4Var.O = i3;
        dw4Var.P = i;
        this.d = new ew4(dw4Var);
    }

    @Override // qhd
    public final boolean a(tf3 tf3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(tf3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        qp2 qp2Var = this.c;
        int i3 = qp2Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = qp2Var.b;
            String str = ovc.a;
            long g0 = j3 + ovc.g0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(g0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // qhd
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // qhd
    public final void c(int i, long j) {
        uhd uhdVar = new uhd(this.c, 1, i, j);
        this.a.S1(uhdVar);
        ew4 ew4Var = this.d;
        rkc rkcVar = this.b;
        rkcVar.g(ew4Var);
        rkcVar.d(uhdVar.e);
    }
}
