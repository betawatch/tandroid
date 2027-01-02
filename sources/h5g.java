// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h5g implements g5g {
    public final g84 a;
    public final p8f b;
    public final ml2 c;
    public final wo4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public h5g(g84 g84Var, p8f p8fVar, ml2 ml2Var, String str, int i) {
        this.a = g84Var;
        this.b = p8fVar;
        this.c = ml2Var;
        int i2 = ml2Var.a;
        int i3 = ml2Var.b;
        int i4 = (ml2Var.d * i2) / 8;
        int i5 = ml2Var.c;
        if (i5 != i4) {
            throw u18.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        vo4 vo4Var = new vo4();
        vo4Var.r = ch7.n("audio/wav");
        vo4Var.s = ch7.n(str);
        vo4Var.i = i7;
        vo4Var.j = i7;
        vo4Var.t = max;
        vo4Var.M = i2;
        int i8 = ml2Var.f;
        vo4Var.N = i8 == 0 ? -1 : i8 << 2;
        vo4Var.O = i3;
        vo4Var.P = i;
        this.d = new wo4(vo4Var);
    }

    @Override // g5g
    public final boolean a(ab3 ab3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(ab3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        ml2 ml2Var = this.c;
        int i3 = ml2Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = ml2Var.b;
            String str = ojf.a;
            long g0 = j3 + ojf.g0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(g0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // g5g
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // g5g
    public final void c(int i, long j) {
        k5g k5gVar = new k5g(this.c, 1, i, j);
        this.a.I1(k5gVar);
        wo4 wo4Var = this.d;
        p8f p8fVar = this.b;
        p8fVar.g(wo4Var);
        p8fVar.d(k5gVar.e);
    }
}
