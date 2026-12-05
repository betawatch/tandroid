// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bl2 extends zr4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public bl2(nzb nzbVar, long j, long j2, boolean z) {
        super(nzbVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new cl2(j, 2, j2);
        }
        boolean z2 = false;
        if (nzbVar.h() != 1) {
            throw new cl2(0);
        }
        mzb m = nzbVar.m(0, new mzb(), 0L);
        long max = Math.max(0L, j);
        if (!z && !m.j && max != 0 && !m.g) {
            throw new cl2(1);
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

    @Override // zr4, nzb
    public final kzb f(int i, kzb kzbVar, boolean z) {
        this.e.f(0, kzbVar, z);
        long j = kzbVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = kzbVar.a;
        Object obj2 = kzbVar.b;
        ea eaVar = ea.c;
        kzbVar.h(obj, obj2, 0, j3, j, kzbVar.f);
        return kzbVar;
    }

    @Override // zr4, nzb
    public final mzb m(int i, mzb mzbVar, long j) {
        this.e.m(0, mzbVar, 0L);
        long j2 = mzbVar.o;
        long j3 = this.f;
        mzbVar.o = j2 + j3;
        mzbVar.l = this.h;
        mzbVar.h = this.i;
        long j4 = mzbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            mzbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            mzbVar.k = max - j3;
        }
        long i0 = wjc.i0(j3);
        long j6 = mzbVar.d;
        if (j6 != -9223372036854775807L) {
            mzbVar.d = j6 + i0;
        }
        long j7 = mzbVar.e;
        if (j7 != -9223372036854775807L) {
            mzbVar.e = j7 + i0;
        }
        return mzbVar;
    }
}
