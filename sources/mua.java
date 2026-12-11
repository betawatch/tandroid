// default package

import android.net.Uri;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mua extends j0c {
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
    public final wff o;
    public final my6 p;
    public final gy6 q;

    static {
        zx6 zx6Var = new zx6();
        zx6Var.a = "SinglePeriodTimeline";
        zx6Var.b = Uri.EMPTY;
        zx6Var.a();
    }

    public mua(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, wff wffVar, my6 my6Var, gy6 gy6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = wffVar;
        my6Var.getClass();
        this.p = my6Var;
        this.q = gy6Var;
    }

    @Override // j0c
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // j0c
    public final g0c f(int i, g0c g0cVar, boolean z) {
        g5f.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ga gaVar = ga.c;
        g0cVar.h(null, obj, 0, this.h, j, false);
        return g0cVar;
    }

    @Override // j0c
    public final int h() {
        return 1;
    }

    @Override // j0c
    public final Object l(int i) {
        g5f.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // j0c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i0c m(int i, i0c i0cVar, long j) {
        long j2;
        g5f.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            i0cVar.b(i0c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return i0cVar;
        }
        j2 = j3;
        i0cVar.b(i0c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return i0cVar;
    }

    @Override // j0c
    public final int o() {
        return 1;
    }
}
