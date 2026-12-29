// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sxf implements rxf {
    public final zb4 a;
    public final e0f b;
    public final wn2 c;
    public final et4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public sxf(zb4 zb4Var, e0f e0fVar, wn2 wn2Var, String str, int i) {
        this.a = zb4Var;
        this.b = e0fVar;
        this.c = wn2Var;
        int i2 = wn2Var.a;
        int i3 = wn2Var.b;
        int i4 = (wn2Var.d * i2) / 8;
        int i5 = wn2Var.c;
        if (i5 != i4) {
            throw u88.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        dt4 dt4Var = new dt4();
        dt4Var.r = xn7.n("audio/wav");
        dt4Var.s = xn7.n(str);
        dt4Var.i = i7;
        dt4Var.j = i7;
        dt4Var.t = max;
        dt4Var.M = i2;
        int i8 = wn2Var.f;
        dt4Var.N = i8 == 0 ? -1 : i8 << 2;
        dt4Var.O = i3;
        dt4Var.P = i;
        this.d = new et4(dt4Var);
    }

    @Override // rxf
    public final boolean a(td3 td3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(td3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        wn2 wn2Var = this.c;
        int i3 = wn2Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = wn2Var.b;
            String str = lbf.a;
            long g0 = j3 + lbf.g0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(g0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // rxf
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // rxf
    public final void c(int i, long j) {
        vxf vxfVar = new vxf(this.c, 1, i, j);
        this.a.h1(vxfVar);
        et4 et4Var = this.d;
        e0f e0fVar = this.b;
        e0fVar.g(et4Var);
        e0fVar.d(vxfVar.e);
    }
}
