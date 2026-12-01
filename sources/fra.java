// default package

import android.net.Uri;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fra extends cxb {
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
    public final qcf o;
    public final jw6 p;
    public final dw6 q;

    static {
        wv6 wv6Var = new wv6();
        wv6Var.a = "SinglePeriodTimeline";
        wv6Var.b = Uri.EMPTY;
        wv6Var.a();
    }

    public fra(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, qcf qcfVar, jw6 jw6Var, dw6 dw6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = qcfVar;
        jw6Var.getClass();
        this.p = jw6Var;
        this.q = dw6Var;
    }

    @Override // cxb
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // cxb
    public final zwb f(int i, zwb zwbVar, boolean z) {
        x1f.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        da daVar = da.c;
        zwbVar.h(null, obj, 0, this.h, j, false);
        return zwbVar;
    }

    @Override // cxb
    public final int h() {
        return 1;
    }

    @Override // cxb
    public final Object l(int i) {
        x1f.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // cxb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bxb m(int i, bxb bxbVar, long j) {
        long j2;
        x1f.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            bxbVar.b(bxb.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return bxbVar;
        }
        j2 = j3;
        bxbVar.b(bxb.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return bxbVar;
    }

    @Override // cxb
    public final int o() {
        return 1;
    }
}
