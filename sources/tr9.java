// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tr9 extends vr9 implements ka3 {
    public final cga f;

    public tr9(ew4 ew4Var, uz5 uz5Var, cga cgaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ew4Var, uz5Var, cgaVar, arrayList, arrayList2, arrayList3);
        this.f = cgaVar;
    }

    @Override // ka3
    public final long C(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // ka3
    public final boolean G0() {
        return this.f.j();
    }

    @Override // ka3
    public final long M(long j, long j2) {
        cga cgaVar = this.f;
        if (cgaVar.f != null) {
            return -9223372036854775807L;
        }
        long c = cgaVar.c(j, j2) + cgaVar.d(j, j2);
        return (cgaVar.f(c, j) + cgaVar.h(c)) - cgaVar.i;
    }

    @Override // ka3
    public final oi9 O(long j) {
        return this.f.i(this, j);
    }

    @Override // ka3
    public final long O0() {
        return this.f.d;
    }

    @Override // ka3
    public final long d(long j) {
        return this.f.h(j);
    }

    @Override // ka3
    public final long n0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // ka3
    public final long n1(long j) {
        return this.f.e(j);
    }

    @Override // ka3
    public final long o(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // ka3
    public final long o1(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // vr9
    public final ka3 b() {
        return this;
    }
}
