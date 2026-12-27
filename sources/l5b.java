// default package

import android.net.Uri;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l5b extends awd {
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
    public final bbh o;
    public final l67 p;
    public final f67 q;

    static {
        y57 y57Var = new y57();
        y57Var.b = "SinglePeriodTimeline";
        y57Var.e = Uri.EMPTY;
        y57Var.a();
    }

    public l5b(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, bbh bbhVar, l67 l67Var, f67 f67Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = bbhVar;
        l67Var.getClass();
        this.p = l67Var;
        this.q = f67Var;
    }

    @Override // awd
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // awd
    public final xvd f(int i, xvd xvdVar, boolean z) {
        i4h.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ha haVar = ha.c;
        xvdVar.h(null, obj, 0, this.h, j, false);
        return xvdVar;
    }

    @Override // awd
    public final int h() {
        return 1;
    }

    @Override // awd
    public final Object l(int i) {
        i4h.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // awd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zvd m(int i, zvd zvdVar, long j) {
        long j2;
        i4h.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            zvdVar.b(zvd.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return zvdVar;
        }
        j2 = j3;
        zvdVar.b(zvd.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return zvdVar;
    }

    @Override // awd
    public final int o() {
        return 1;
    }
}
