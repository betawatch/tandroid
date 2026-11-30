// default package

import android.net.Uri;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class soa extends qub {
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
    public final w9f o;
    public final ju6 p;
    public final du6 q;

    static {
        wt6 wt6Var = new wt6();
        wt6Var.a = "SinglePeriodTimeline";
        wt6Var.b = Uri.EMPTY;
        wt6Var.a();
    }

    public soa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, w9f w9fVar, ju6 ju6Var, du6 du6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = w9fVar;
        ju6Var.getClass();
        this.p = ju6Var;
        this.q = du6Var;
    }

    @Override // qub
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // qub
    public final nub f(int i, nub nubVar, boolean z) {
        yye.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        da daVar = da.c;
        nubVar.h(null, obj, 0, this.h, j, false);
        return nubVar;
    }

    @Override // qub
    public final int h() {
        return 1;
    }

    @Override // qub
    public final Object l(int i) {
        yye.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // qub
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pub m(int i, pub pubVar, long j) {
        long j2;
        yye.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            pubVar.b(pub.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return pubVar;
        }
        j2 = j3;
        pubVar.b(pub.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return pubVar;
    }

    @Override // qub
    public final int o() {
        return 1;
    }
}
