// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class r4d implements q4d {
    public final ka4 a;
    public final p9c b;
    public final iv9 c;
    public final or4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public r4d(ka4 ka4Var, p9c p9cVar, iv9 iv9Var, String str, int i) {
        this.a = ka4Var;
        this.b = p9cVar;
        this.c = iv9Var;
        int i2 = iv9Var.a;
        int i3 = iv9Var.b;
        int i4 = (iv9Var.d * i2) / 8;
        int i5 = iv9Var.c;
        if (i5 != i4) {
            throw u48.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        nr4 nr4Var = new nr4();
        nr4Var.r = al7.n("audio/wav");
        nr4Var.s = al7.n(str);
        nr4Var.i = i7;
        nr4Var.j = i7;
        nr4Var.t = max;
        nr4Var.M = i2;
        int i8 = iv9Var.e;
        nr4Var.N = i8 == 0 ? -1 : i8 << 2;
        nr4Var.O = i3;
        nr4Var.P = i;
        this.d = new or4(nr4Var);
    }

    @Override // q4d
    public final boolean a(hd3 hd3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(hd3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        iv9 iv9Var = this.c;
        int i3 = iv9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = iv9Var.b;
            String str = dkc.a;
            long b0 = j3 + dkc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // q4d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // q4d
    public final void c(int i, long j) {
        u4d u4dVar = new u4d(this.c, 1, i, j);
        this.a.l0(u4dVar);
        or4 or4Var = this.d;
        p9c p9cVar = this.b;
        p9cVar.g(or4Var);
        p9cVar.d(u4dVar.e);
    }
}
