// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rm9 extends tm9 implements z83 {
    public final eaa f;

    public rm9(is4 is4Var, lv5 lv5Var, eaa eaaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(is4Var, lv5Var, eaaVar, arrayList, arrayList2, arrayList3);
        this.f = eaaVar;
    }

    @Override // z83
    public final long I(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // z83
    public final boolean I1() {
        return this.f.j();
    }

    @Override // z83
    public final long K0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // z83
    public final long R(long j, long j2) {
        eaa eaaVar = this.f;
        if (eaaVar.f != null) {
            return -9223372036854775807L;
        }
        long c = eaaVar.c(j, j2) + eaaVar.d(j, j2);
        return (eaaVar.f(c, j) + eaaVar.h(c)) - eaaVar.i;
    }

    @Override // z83
    public final od9 T(long j) {
        return this.f.i(this, j);
    }

    @Override // z83
    public final long a(long j) {
        return this.f.h(j);
    }

    @Override // z83
    public final long c2() {
        return this.f.d;
    }

    @Override // z83
    public final long l2(long j) {
        return this.f.e(j);
    }

    @Override // z83
    public final long n2(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // z83
    public final long x(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // tm9
    public final z83 c() {
        return this;
    }
}
