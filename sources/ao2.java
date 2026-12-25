// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ao2 extends tx4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public ao2(lbc lbcVar, long j, long j2, boolean z) {
        super(lbcVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new bo2(j, 2, j2);
        }
        boolean z2 = false;
        if (lbcVar.h() != 1) {
            throw new bo2(0);
        }
        kbc m = lbcVar.m(0, new kbc(), 0L);
        long max = Math.max(0L, j);
        if (!z && !m.j && max != 0 && !m.g) {
            throw new bo2(1);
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

    @Override // tx4, lbc
    public final ibc f(int i, ibc ibcVar, boolean z) {
        this.e.f(0, ibcVar, z);
        long j = ibcVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = ibcVar.a;
        Object obj2 = ibcVar.b;
        ha haVar = ha.c;
        ibcVar.h(obj, obj2, 0, j3, j, ibcVar.f);
        return ibcVar;
    }

    @Override // tx4, lbc
    public final kbc m(int i, kbc kbcVar, long j) {
        this.e.m(0, kbcVar, 0L);
        long j2 = kbcVar.o;
        long j3 = this.f;
        kbcVar.o = j2 + j3;
        kbcVar.l = this.h;
        kbcVar.h = this.i;
        long j4 = kbcVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            kbcVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            kbcVar.k = max - j3;
        }
        long n0 = swc.n0(j3);
        long j6 = kbcVar.d;
        if (j6 != -9223372036854775807L) {
            kbcVar.d = j6 + n0;
        }
        long j7 = kbcVar.e;
        if (j7 != -9223372036854775807L) {
            kbcVar.e = j7 + n0;
        }
        return kbcVar;
    }
}
