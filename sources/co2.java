// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class co2 extends vx4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public co2(wcc wccVar, long j, long j2, boolean z) {
        super(wccVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new do2(j, 2, j2);
        }
        boolean z2 = false;
        if (wccVar.h() != 1) {
            throw new do2(0);
        }
        vcc m = wccVar.m(0, new vcc(), 0L);
        long max = Math.max(0L, j);
        if (!z && !m.j && max != 0 && !m.g) {
            throw new do2(1);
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

    @Override // vx4, wcc
    public final tcc f(int i, tcc tccVar, boolean z) {
        this.e.f(0, tccVar, z);
        long j = tccVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = tccVar.a;
        Object obj2 = tccVar.b;
        ha haVar = ha.c;
        tccVar.h(obj, obj2, 0, j3, j, tccVar.f);
        return tccVar;
    }

    @Override // vx4, wcc
    public final vcc m(int i, vcc vccVar, long j) {
        this.e.m(0, vccVar, 0L);
        long j2 = vccVar.o;
        long j3 = this.f;
        vccVar.o = j2 + j3;
        vccVar.l = this.h;
        vccVar.h = this.i;
        long j4 = vccVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            vccVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            vccVar.k = max - j3;
        }
        long n0 = ayc.n0(j3);
        long j6 = vccVar.d;
        if (j6 != -9223372036854775807L) {
            vccVar.d = j6 + n0;
        }
        long j7 = vccVar.e;
        if (j7 != -9223372036854775807L) {
            vccVar.e = j7 + n0;
        }
        return vccVar;
    }
}
