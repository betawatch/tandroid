// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rl9 extends tl9 implements k83 {
    public final l9a f;

    public rl9(et4 et4Var, fv5 fv5Var, l9a l9aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(et4Var, fv5Var, l9aVar, arrayList, arrayList2, arrayList3);
        this.f = l9aVar;
    }

    @Override // k83
    public final long C(long j, long j2) {
        l9a l9aVar = this.f;
        if (l9aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = l9aVar.c(j, j2) + l9aVar.d(j, j2);
        return (l9aVar.f(c, j) + l9aVar.h(c)) - l9aVar.i;
    }

    @Override // k83
    public final vc9 D(long j) {
        return this.f.i(this, j);
    }

    @Override // k83
    public final boolean K0() {
        return this.f.j();
    }

    @Override // k83
    public final long M0() {
        return this.f.d;
    }

    @Override // k83
    public final long N0(long j) {
        return this.f.e(j);
    }

    @Override // k83
    public final long b(long j) {
        return this.f.h(j);
    }

    @Override // k83
    public final long i1(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // k83
    public final long p0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // k83
    public final long q(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // k83
    public final long x(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // tl9
    public final k83 c() {
        return this;
    }
}
