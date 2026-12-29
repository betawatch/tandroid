// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gl2 extends rt4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public gl2(dqe dqeVar, long j, long j2, boolean z) {
        super(dqeVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new hl2(j, 2, j2);
        }
        boolean z2 = false;
        if (dqeVar.h() != 1) {
            throw new hl2(0);
        }
        cqe m = dqeVar.m(0, new cqe(), 0L);
        long max = Math.max(0L, j);
        if (!z && !m.j && max != 0 && !m.g) {
            throw new hl2(1);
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

    @Override // rt4, dqe
    public final aqe f(int i, aqe aqeVar, boolean z) {
        this.e.f(0, aqeVar, z);
        long j = aqeVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = aqeVar.a;
        Object obj2 = aqeVar.b;
        fa faVar = fa.c;
        aqeVar.h(obj, obj2, 0, j3, j, aqeVar.f);
        return aqeVar;
    }

    @Override // rt4, dqe
    public final cqe m(int i, cqe cqeVar, long j) {
        this.e.m(0, cqeVar, 0L);
        long j2 = cqeVar.o;
        long j3 = this.f;
        cqeVar.o = j2 + j3;
        cqeVar.l = this.h;
        cqeVar.h = this.i;
        long j4 = cqeVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            cqeVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            cqeVar.k = max - j3;
        }
        long n0 = lbf.n0(j3);
        long j6 = cqeVar.d;
        if (j6 != -9223372036854775807L) {
            cqeVar.d = j6 + n0;
        }
        long j7 = cqeVar.e;
        if (j7 != -9223372036854775807L) {
            cqeVar.e = j7 + n0;
        }
        return cqeVar;
    }
}
