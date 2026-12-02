// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ok2 extends wq4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public ok2(exb exbVar, long j, long j2, boolean z) {
        super(exbVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new pk2(j, 2, j2);
        }
        boolean z2 = false;
        if (exbVar.h() != 1) {
            throw new pk2(0);
        }
        dxb m = exbVar.m(0, new dxb(), 0L);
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

    @Override // wq4, exb
    public final bxb f(int i, bxb bxbVar, boolean z) {
        this.e.f(0, bxbVar, z);
        long j = bxbVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = bxbVar.a;
        Object obj2 = bxbVar.b;
        da daVar = da.c;
        bxbVar.h(obj, obj2, 0, j3, j, bxbVar.f);
        return bxbVar;
    }

    @Override // wq4, exb
    public final dxb m(int i, dxb dxbVar, long j) {
        this.e.m(0, dxbVar, 0L);
        long j2 = dxbVar.o;
        long j3 = this.f;
        dxbVar.o = j2 + j3;
        dxbVar.l = this.h;
        dxbVar.h = this.i;
        long j4 = dxbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            dxbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            dxbVar.k = max - j3;
        }
        long i0 = mhc.i0(j3);
        long j6 = dxbVar.d;
        if (j6 != -9223372036854775807L) {
            dxbVar.d = j6 + i0;
        }
        long j7 = dxbVar.e;
        if (j7 != -9223372036854775807L) {
            dxbVar.e = j7 + i0;
        }
        return dxbVar;
    }
}
