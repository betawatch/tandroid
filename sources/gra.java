// default package

import android.net.Uri;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class gra extends exb {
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
    public final rcf o;
    public final iw6 p;
    public final cw6 q;

    static {
        vv6 vv6Var = new vv6();
        vv6Var.a = "SinglePeriodTimeline";
        vv6Var.b = Uri.EMPTY;
        vv6Var.a();
    }

    public gra(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, rcf rcfVar, iw6 iw6Var, cw6 cw6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = rcfVar;
        iw6Var.getClass();
        this.p = iw6Var;
        this.q = cw6Var;
    }

    @Override // exb
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // exb
    public final bxb f(int i, bxb bxbVar, boolean z) {
        y1f.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        da daVar = da.c;
        bxbVar.h(null, obj, 0, this.h, j, false);
        return bxbVar;
    }

    @Override // exb
    public final int h() {
        return 1;
    }

    @Override // exb
    public final Object l(int i) {
        y1f.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // exb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dxb m(int i, dxb dxbVar, long j) {
        long j2;
        y1f.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            dxbVar.b(dxb.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return dxbVar;
        }
        j2 = j3;
        dxbVar.b(dxb.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return dxbVar;
    }

    @Override // exb
    public final int o() {
        return 1;
    }
}
