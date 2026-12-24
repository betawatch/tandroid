// default package

import android.net.Uri;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s5b extends wcc {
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
    public final vrf o;
    public final s67 p;
    public final m67 q;

    static {
        f67 f67Var = new f67();
        f67Var.b = "SinglePeriodTimeline";
        f67Var.e = Uri.EMPTY;
        f67Var.a();
    }

    public s5b(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, vrf vrfVar, s67 s67Var, m67 m67Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = vrfVar;
        s67Var.getClass();
        this.p = s67Var;
        this.q = m67Var;
    }

    @Override // wcc
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // wcc
    public final tcc f(int i, tcc tccVar, boolean z) {
        alf.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ha haVar = ha.c;
        tccVar.h(null, obj, 0, this.h, j, false);
        return tccVar;
    }

    @Override // wcc
    public final int h() {
        return 1;
    }

    @Override // wcc
    public final Object l(int i) {
        alf.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // wcc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vcc m(int i, vcc vccVar, long j) {
        long j2;
        alf.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            vccVar.b(vcc.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return vccVar;
        }
        j2 = j3;
        vccVar.b(vcc.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return vccVar;
    }

    @Override // wcc
    public final int o() {
        return 1;
    }
}
