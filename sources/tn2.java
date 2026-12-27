// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tn2 extends ox4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public tn2(nud nudVar, long j, long j2, boolean z) {
        super(nudVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new un2(j, 2, j2);
        }
        boolean z2 = false;
        if (nudVar.h() != 1) {
            throw new un2(0);
        }
        mud m = nudVar.m(0, new mud(), 0L);
        long max = Math.max(0L, j);
        if (!z && !m.j && max != 0 && !m.g) {
            throw new un2(1);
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

    @Override // ox4, nud
    public final kud f(int i, kud kudVar, boolean z) {
        this.e.f(0, kudVar, z);
        long j = kudVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = kudVar.a;
        Object obj2 = kudVar.b;
        ha haVar = ha.c;
        kudVar.h(obj, obj2, 0, j3, j, kudVar.f);
        return kudVar;
    }

    @Override // ox4, nud
    public final mud m(int i, mud mudVar, long j) {
        this.e.m(0, mudVar, 0L);
        long j2 = mudVar.o;
        long j3 = this.f;
        mudVar.o = j2 + j3;
        mudVar.l = this.h;
        mudVar.h = this.i;
        long j4 = mudVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            mudVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            mudVar.k = max - j3;
        }
        long n0 = ufe.n0(j3);
        long j6 = mudVar.d;
        if (j6 != -9223372036854775807L) {
            mudVar.d = j6 + n0;
        }
        long j7 = mudVar.e;
        if (j7 != -9223372036854775807L) {
            mudVar.e = j7 + n0;
        }
        return mudVar;
    }
}
