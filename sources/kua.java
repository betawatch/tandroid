// default package

import android.net.Uri;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kua extends cne {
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
    public final egi o;
    public final nz6 p;
    public final hz6 q;

    static {
        az6 az6Var = new az6();
        az6Var.b = "SinglePeriodTimeline";
        az6Var.e = Uri.EMPTY;
        az6Var.a();
    }

    public kua(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, egi egiVar, nz6 nz6Var, hz6 hz6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = egiVar;
        nz6Var.getClass();
        this.p = nz6Var;
        this.q = hz6Var;
    }

    @Override // cne
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // cne
    public final zme f(int i, zme zmeVar, boolean z) {
        evh.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        fa faVar = fa.c;
        zmeVar.h(null, obj, 0, this.h, j, false);
        return zmeVar;
    }

    @Override // cne
    public final int h() {
        return 1;
    }

    @Override // cne
    public final Object l(int i) {
        evh.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // cne
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bne m(int i, bne bneVar, long j) {
        long j2;
        evh.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            bneVar.b(bne.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return bneVar;
        }
        j2 = j3;
        bneVar.b(bne.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return bneVar;
    }

    @Override // cne
    public final int o() {
        return 1;
    }
}
