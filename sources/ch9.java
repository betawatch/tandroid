// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ch9 extends eh9 implements i83 {
    public final s4a f;

    public ch9(cr4 cr4Var, is5 is5Var, s4a s4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(cr4Var, is5Var, s4aVar, arrayList, arrayList2, arrayList3);
        this.f = s4aVar;
    }

    @Override // i83
    public final boolean H() {
        return this.f.j();
    }

    @Override // i83
    public final long Q() {
        return this.f.d;
    }

    @Override // i83
    public final long W(long j) {
        return this.f.e(j);
    }

    @Override // i83
    public final long Y(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // i83
    public final long f(long j) {
        return this.f.h(j);
    }

    @Override // i83
    public final long k(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // i83
    public final long l(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // i83
    public final long o(long j, long j2) {
        s4a s4aVar = this.f;
        if (s4aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = s4aVar.c(j, j2) + s4aVar.d(j, j2);
        return (s4aVar.f(c, j) + s4aVar.h(c)) - s4aVar.i;
    }

    @Override // i83
    public final w79 v(long j) {
        return this.f.i(this, j);
    }

    @Override // i83
    public final long w(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // eh9
    public final i83 b() {
        return this;
    }
}
