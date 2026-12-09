// default package

import android.net.Uri;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sua extends o0c {
    public static final Object r = new Object();
    public final long e;
    public final long f;
    public final long g = -9223372036854775807L;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final egf o;
    public final yy6 p;
    public final sy6 q;

    static {
        ly6 ly6Var = new ly6();
        ly6Var.a = "SinglePeriodTimeline";
        ly6Var.b = Uri.EMPTY;
        ly6Var.a();
    }

    public sua(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, egf egfVar, yy6 yy6Var, sy6 sy6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = egfVar;
        yy6Var.getClass();
        this.p = yy6Var;
        this.q = sy6Var;
    }

    @Override // o0c
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // o0c
    public final l0c f(int i, l0c l0cVar, boolean z) {
        p5f.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ga gaVar = ga.c;
        l0cVar.h(null, obj, 0, this.h, j, false);
        return l0cVar;
    }

    @Override // o0c
    public final int h() {
        return 1;
    }

    @Override // o0c
    public final Object l(int i) {
        p5f.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // o0c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n0c m(int i, n0c n0cVar, long j) {
        long j2;
        p5f.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            n0cVar.b(n0c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return n0cVar;
        }
        j2 = j3;
        n0cVar.b(n0c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return n0cVar;
    }

    @Override // o0c
    public final int o() {
        return 1;
    }
}
