// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tj2 extends dr4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public tj2(zye zyeVar, long j, long j2, boolean z) {
        super(zyeVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new uj2(j, 2, j2);
        }
        boolean z2 = false;
        if (zyeVar.h() != 1) {
            throw new uj2(0);
        }
        yye m = zyeVar.m(0, new yye(), 0L);
        long max = Math.max(0L, j);
        if (!z && !m.j && max != 0 && !m.g) {
            throw new uj2(1);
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

    @Override // dr4, zye
    public final wye f(int i, wye wyeVar, boolean z) {
        this.e.f(0, wyeVar, z);
        long j = wyeVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = wyeVar.a;
        Object obj2 = wyeVar.b;
        ha haVar = ha.c;
        wyeVar.h(obj, obj2, 0, j3, j, wyeVar.f);
        return wyeVar;
    }

    @Override // dr4, zye
    public final yye m(int i, yye yyeVar, long j) {
        this.e.m(0, yyeVar, 0L);
        long j2 = yyeVar.o;
        long j3 = this.f;
        yyeVar.o = j2 + j3;
        yyeVar.l = this.h;
        yyeVar.h = this.i;
        long j4 = yyeVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            yyeVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            yyeVar.k = max - j3;
        }
        long n0 = pjf.n0(j3);
        long j6 = yyeVar.d;
        if (j6 != -9223372036854775807L) {
            yyeVar.d = j6 + n0;
        }
        long j7 = yyeVar.e;
        if (j7 != -9223372036854775807L) {
            yyeVar.e = j7 + n0;
        }
        return yyeVar;
    }
}
