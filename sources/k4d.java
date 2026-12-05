// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class k4d implements j4d {
    public final ga4 a;
    public final j9c b;
    public final xu9 c;
    public final mr4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public k4d(ga4 ga4Var, j9c j9cVar, xu9 xu9Var, String str, int i) {
        this.a = ga4Var;
        this.b = j9cVar;
        this.c = xu9Var;
        int i2 = xu9Var.a;
        int i3 = xu9Var.b;
        int i4 = (xu9Var.d * i2) / 8;
        int i5 = xu9Var.c;
        if (i5 != i4) {
            throw o48.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        lr4 lr4Var = new lr4();
        lr4Var.r = uk7.n("audio/wav");
        lr4Var.s = uk7.n(str);
        lr4Var.i = i7;
        lr4Var.j = i7;
        lr4Var.t = max;
        lr4Var.M = i2;
        int i8 = xu9Var.e;
        lr4Var.N = i8 == 0 ? -1 : i8 << 2;
        lr4Var.O = i3;
        lr4Var.P = i;
        this.d = new mr4(lr4Var);
    }

    @Override // j4d
    public final boolean a(bd3 bd3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(bd3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        xu9 xu9Var = this.c;
        int i3 = xu9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = xu9Var.b;
            String str = wjc.a;
            long b0 = j3 + wjc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // j4d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // j4d
    public final void c(int i, long j) {
        n4d n4dVar = new n4d(this.c, 1, i, j);
        this.a.m0(n4dVar);
        mr4 mr4Var = this.d;
        j9c j9cVar = this.b;
        j9cVar.g(mr4Var);
        j9cVar.d(n4dVar.e);
    }
}
