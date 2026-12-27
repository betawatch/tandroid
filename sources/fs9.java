// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fs9 extends hs9 implements fb3 {
    public final lga f;

    public fs9(bx4 bx4Var, r06 r06Var, lga lgaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(bx4Var, r06Var, lgaVar, arrayList, arrayList2, arrayList3);
        this.f = lgaVar;
    }

    @Override // fb3
    public final long B0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // fb3
    public final long C(long j, long j2) {
        lga lgaVar = this.f;
        if (lgaVar.f != null) {
            return -9223372036854775807L;
        }
        long c = lgaVar.c(j, j2) + lgaVar.d(j, j2);
        return (lgaVar.f(c, j) + lgaVar.h(c)) - lgaVar.i;
    }

    @Override // fb3
    public final dj9 N(long j) {
        return this.f.i(this, j);
    }

    @Override // fb3
    public final long R1() {
        return this.f.d;
    }

    @Override // fb3
    public final long Z1(long j) {
        return this.f.e(j);
    }

    @Override // fb3
    public final long b2(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // fb3
    public final long f(long j) {
        return this.f.h(j);
    }

    @Override // fb3
    public final boolean s1() {
        return this.f.j();
    }

    @Override // fb3
    public final long t(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // fb3
    public final long y(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // hs9
    public final fb3 b() {
        return this;
    }
}
