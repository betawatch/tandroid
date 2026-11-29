// default package

import android.net.Uri;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class apa extends cvb {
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
    public final iaf o;
    public final dv6 p;
    public final xu6 q;

    static {
        qu6 qu6Var = new qu6();
        qu6Var.a = "SinglePeriodTimeline";
        qu6Var.b = Uri.EMPTY;
        qu6Var.a();
    }

    public apa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, iaf iafVar, dv6 dv6Var, xu6 xu6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = iafVar;
        dv6Var.getClass();
        this.p = dv6Var;
        this.q = xu6Var;
    }

    @Override // cvb
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // cvb
    public final zub f(int i, zub zubVar, boolean z) {
        kze.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ea eaVar = ea.c;
        zubVar.h(null, obj, 0, this.h, j, false);
        return zubVar;
    }

    @Override // cvb
    public final int h() {
        return 1;
    }

    @Override // cvb
    public final Object l(int i) {
        kze.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // cvb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bvb m(int i, bvb bvbVar, long j) {
        long j2;
        kze.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            bvbVar.b(bvb.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return bvbVar;
        }
        j2 = j3;
        bvbVar.b(bvb.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return bvbVar;
    }

    @Override // cvb
    public final int o() {
        return 1;
    }
}
