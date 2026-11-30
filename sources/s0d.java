// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class s0d implements r0d {
    public final r84 a;
    public final v5c b;
    public final yr9 c;
    public final np4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public s0d(r84 r84Var, v5c v5cVar, yr9 yr9Var, String str, int i) {
        this.a = r84Var;
        this.b = v5cVar;
        this.c = yr9Var;
        int i2 = yr9Var.a;
        int i3 = yr9Var.b;
        int i4 = (yr9Var.d * i2) / 8;
        int i5 = yr9Var.c;
        if (i5 != i4) {
            throw l18.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        mp4 mp4Var = new mp4();
        mp4Var.r = oi7.n("audio/wav");
        mp4Var.s = oi7.n(str);
        mp4Var.i = i7;
        mp4Var.j = i7;
        mp4Var.t = max;
        mp4Var.M = i2;
        int i8 = yr9Var.e;
        mp4Var.N = i8 == 0 ? -1 : i8 << 2;
        mp4Var.O = i3;
        mp4Var.P = i;
        this.d = new np4(mp4Var);
    }

    @Override // r0d
    public final boolean a(ob3 ob3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(ob3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        yr9 yr9Var = this.c;
        int i3 = yr9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = yr9Var.b;
            String str = egc.a;
            long b0 = j3 + egc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // r0d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // r0d
    public final void c(int i, long j) {
        v0d v0dVar = new v0d(this.c, 1, i, j);
        this.a.m0(v0dVar);
        np4 np4Var = this.d;
        v5c v5cVar = this.b;
        v5cVar.g(np4Var);
        v5cVar.d(v0dVar.e);
    }
}
