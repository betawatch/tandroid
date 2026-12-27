// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class un2 extends px4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public un2(awd awdVar, long j, long j2, boolean z) {
        super(awdVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new vn2(j, 2, j2);
        }
        boolean z2 = false;
        if (awdVar.h() != 1) {
            throw new vn2(0);
        }
        zvd m = awdVar.m(0, new zvd(), 0L);
        long max = Math.max(0L, j);
        if (!z && !m.j && max != 0 && !m.g) {
            throw new vn2(1);
        }
        long max2 = j2 == Long.MIN_VALUE ? m.l : Math.max(0L, j2);
        long j3 = m.l;
        if (j3 != -9223372036854775807L) {
            max2 = max2 > j3 ? j3 : max2;
            if (max > max2) {
                max = max2;
            }
        }
        this.f = max;
        this.g = max2;
        this.h = max2 != -9223372036854775807L ? max2 - max : -9223372036854775807L;
        if (m.h && (max2 == -9223372036854775807L || (j3 != -9223372036854775807L && max2 == j3))) {
            z2 = true;
        }
        this.i = z2;
    }

    @Override // px4, awd
    public final xvd f(int i, xvd xvdVar, boolean z) {
        this.e.f(0, xvdVar, z);
        long j = xvdVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = xvdVar.a;
        Object obj2 = xvdVar.b;
        ha haVar = ha.c;
        xvdVar.h(obj, obj2, 0, j3, j, xvdVar.f);
        return xvdVar;
    }

    @Override // px4, awd
    public final zvd m(int i, zvd zvdVar, long j) {
        this.e.m(0, zvdVar, 0L);
        long j2 = zvdVar.o;
        long j3 = this.f;
        zvdVar.o = j2 + j3;
        zvdVar.l = this.h;
        zvdVar.h = this.i;
        long j4 = zvdVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            zvdVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            zvdVar.k = max - j3;
        }
        long n0 = ghe.n0(j3);
        long j6 = zvdVar.d;
        if (j6 != -9223372036854775807L) {
            zvdVar.d = j6 + n0;
        }
        long j7 = zvdVar.e;
        if (j7 != -9223372036854775807L) {
            zvdVar.e = j7 + n0;
        }
        return zvdVar;
    }
}
