// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bzc implements azc {
    public final p84 a;
    public final o4c b;
    public final qq9 c;
    public final ip4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public bzc(p84 p84Var, o4c o4cVar, qq9 qq9Var, String str, int i) {
        this.a = p84Var;
        this.b = o4cVar;
        this.c = qq9Var;
        int i2 = qq9Var.a;
        int i3 = qq9Var.b;
        int i4 = (qq9Var.d * i2) / 8;
        int i5 = qq9Var.c;
        if (i5 != i4) {
            throw e08.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        hp4 hp4Var = new hp4();
        hp4Var.r = lh7.n("audio/wav");
        hp4Var.s = lh7.n(str);
        hp4Var.i = i7;
        hp4Var.j = i7;
        hp4Var.t = max;
        hp4Var.M = i2;
        int i8 = qq9Var.e;
        hp4Var.N = i8 == 0 ? -1 : i8 << 2;
        hp4Var.O = i3;
        hp4Var.P = i;
        this.d = new ip4(hp4Var);
    }

    @Override // azc
    public final boolean a(lb3 lb3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(lb3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        qq9 qq9Var = this.c;
        int i3 = qq9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = qq9Var.b;
            String str = xec.a;
            long b0 = j3 + xec.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // azc
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // azc
    public final void c(int i, long j) {
        ezc ezcVar = new ezc(this.c, 1, i, j);
        this.a.m0(ezcVar);
        ip4 ip4Var = this.d;
        o4c o4cVar = this.b;
        o4cVar.g(ip4Var);
        o4cVar.d(ezcVar.e);
    }
}
