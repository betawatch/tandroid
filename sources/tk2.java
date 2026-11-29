// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tk2 extends aq4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public tk2(cvb cvbVar, long j, long j2, boolean z) {
        super(cvbVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new uk2(j, 2, j2);
        }
        boolean z2 = false;
        if (cvbVar.h() != 1) {
            throw new uk2(0);
        }
        bvb m = cvbVar.m(0, new bvb(), 0L);
        long max = Math.max(0L, j);
        if (!z && !m.j && max != 0 && !m.g) {
            throw new uk2(1);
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

    @Override // aq4, cvb
    public final zub f(int i, zub zubVar, boolean z) {
        this.e.f(0, zubVar, z);
        long j = zubVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = zubVar.a;
        Object obj2 = zubVar.b;
        ea eaVar = ea.c;
        zubVar.h(obj, obj2, 0, j3, j, zubVar.f);
        return zubVar;
    }

    @Override // aq4, cvb
    public final bvb m(int i, bvb bvbVar, long j) {
        this.e.m(0, bvbVar, 0L);
        long j2 = bvbVar.o;
        long j3 = this.f;
        bvbVar.o = j2 + j3;
        bvbVar.l = this.h;
        bvbVar.h = this.i;
        long j4 = bvbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            bvbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            bvbVar.k = max - j3;
        }
        long i0 = ifc.i0(j3);
        long j6 = bvbVar.d;
        if (j6 != -9223372036854775807L) {
            bvbVar.d = j6 + i0;
        }
        long j7 = bvbVar.e;
        if (j7 != -9223372036854775807L) {
            bvbVar.e = j7 + i0;
        }
        return bvbVar;
    }
}
