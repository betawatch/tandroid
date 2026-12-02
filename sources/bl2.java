// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bl2 extends qr4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public bl2(xxb xxbVar, long j, long j2, boolean z) {
        super(xxbVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new cl2(j, 2, j2);
        }
        boolean z2 = false;
        if (xxbVar.h() != 1) {
            throw new cl2(0);
        }
        wxb m = xxbVar.m(0, new wxb(), 0L);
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

    @Override // qr4, xxb
    public final uxb f(int i, uxb uxbVar, boolean z) {
        this.e.f(0, uxbVar, z);
        long j = uxbVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = uxbVar.a;
        Object obj2 = uxbVar.b;
        ea eaVar = ea.c;
        uxbVar.h(obj, obj2, 0, j3, j, uxbVar.f);
        return uxbVar;
    }

    @Override // qr4, xxb
    public final wxb m(int i, wxb wxbVar, long j) {
        this.e.m(0, wxbVar, 0L);
        long j2 = wxbVar.o;
        long j3 = this.f;
        wxbVar.o = j2 + j3;
        wxbVar.l = this.h;
        wxbVar.h = this.i;
        long j4 = wxbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            wxbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            wxbVar.k = max - j3;
        }
        long i0 = hic.i0(j3);
        long j6 = wxbVar.d;
        if (j6 != -9223372036854775807L) {
            wxbVar.d = j6 + i0;
        }
        long j7 = wxbVar.e;
        if (j7 != -9223372036854775807L) {
            wxbVar.e = j7 + i0;
        }
        return wxbVar;
    }
}
