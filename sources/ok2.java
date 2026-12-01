// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ok2 extends xq4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public ok2(cxb cxbVar, long j, long j2, boolean z) {
        super(cxbVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new pk2(j, 2, j2);
        }
        boolean z2 = false;
        if (cxbVar.h() != 1) {
            throw new pk2(0);
        }
        bxb m = cxbVar.m(0, new bxb(), 0L);
        long max = Math.max(0L, j);
        if (!z && !m.j && max != 0 && !m.g) {
            throw new pk2(1);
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

    @Override // xq4, cxb
    public final zwb f(int i, zwb zwbVar, boolean z) {
        this.e.f(0, zwbVar, z);
        long j = zwbVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = zwbVar.a;
        Object obj2 = zwbVar.b;
        da daVar = da.c;
        zwbVar.h(obj, obj2, 0, j3, j, zwbVar.f);
        return zwbVar;
    }

    @Override // xq4, cxb
    public final bxb m(int i, bxb bxbVar, long j) {
        this.e.m(0, bxbVar, 0L);
        long j2 = bxbVar.o;
        long j3 = this.f;
        bxbVar.o = j2 + j3;
        bxbVar.l = this.h;
        bxbVar.h = this.i;
        long j4 = bxbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            bxbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            bxbVar.k = max - j3;
        }
        long i0 = jhc.i0(j3);
        long j6 = bxbVar.d;
        if (j6 != -9223372036854775807L) {
            bxbVar.d = j6 + i0;
        }
        long j7 = bxbVar.e;
        if (j7 != -9223372036854775807L) {
            bxbVar.e = j7 + i0;
        }
        return bxbVar;
    }
}
