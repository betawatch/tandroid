// default package

import android.net.Uri;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m4b extends nud {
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
    public final m9h o;
    public final x57 p;
    public final r57 q;

    static {
        k57 k57Var = new k57();
        k57Var.b = "SinglePeriodTimeline";
        k57Var.e = Uri.EMPTY;
        k57Var.a();
    }

    public m4b(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, m9h m9hVar, x57 x57Var, r57 r57Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = m9hVar;
        x57Var.getClass();
        this.p = x57Var;
        this.q = r57Var;
    }

    @Override // nud
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // nud
    public final kud f(int i, kud kudVar, boolean z) {
        v2h.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ha haVar = ha.c;
        kudVar.h(null, obj, 0, this.h, j, false);
        return kudVar;
    }

    @Override // nud
    public final int h() {
        return 1;
    }

    @Override // nud
    public final Object l(int i) {
        v2h.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // nud
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mud m(int i, mud mudVar, long j) {
        long j2;
        v2h.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            mudVar.b(mud.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return mudVar;
        }
        j2 = j3;
        mudVar.b(mud.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return mudVar;
    }

    @Override // nud
    public final int o() {
        return 1;
    }
}
