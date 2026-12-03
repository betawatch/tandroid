// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class cl2 extends rr4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public cl2(wxb wxbVar, long j, long j2, boolean z) {
        super(wxbVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new dl2(j, 2, j2);
        }
        boolean z2 = false;
        if (wxbVar.h() != 1) {
            throw new dl2(0);
        }
        vxb m = wxbVar.m(0, new vxb(), 0L);
        long max = Math.max(0L, j);
        if (!z && !m.j && max != 0 && !m.g) {
            throw new dl2(1);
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

    @Override // rr4, wxb
    public final txb f(int i, txb txbVar, boolean z) {
        this.e.f(0, txbVar, z);
        long j = txbVar.e - this.f;
        long j2 = this.h;
        long j3 = j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L;
        Object obj = txbVar.a;
        Object obj2 = txbVar.b;
        ea eaVar = ea.c;
        txbVar.h(obj, obj2, 0, j3, j, txbVar.f);
        return txbVar;
    }

    @Override // rr4, wxb
    public final vxb m(int i, vxb vxbVar, long j) {
        this.e.m(0, vxbVar, 0L);
        long j2 = vxbVar.o;
        long j3 = this.f;
        vxbVar.o = j2 + j3;
        vxbVar.l = this.h;
        vxbVar.h = this.i;
        long j4 = vxbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            vxbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            vxbVar.k = max - j3;
        }
        long i0 = hic.i0(j3);
        long j6 = vxbVar.d;
        if (j6 != -9223372036854775807L) {
            vxbVar.d = j6 + i0;
        }
        long j7 = vxbVar.e;
        if (j7 != -9223372036854775807L) {
            vxbVar.e = j7 + i0;
        }
        return vxbVar;
    }
}
