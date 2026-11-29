// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class me9 extends oe9 implements r73 {
    public final b2a f;

    public me9(np4 np4Var, kq5 kq5Var, b2a b2aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(np4Var, kq5Var, b2aVar, arrayList, arrayList2, arrayList3);
        this.f = b2aVar;
    }

    @Override // r73
    public final long G(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // r73
    public final boolean N() {
        return this.f.j();
    }

    @Override // r73
    public final long T() {
        return this.f.d;
    }

    @Override // r73
    public final long W(long j) {
        return this.f.e(j);
    }

    @Override // r73
    public final long Z(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // r73
    public final long f(long j) {
        return this.f.h(j);
    }

    @Override // r73
    public final long k(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // r73
    public final long p(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // r73
    public final long s(long j, long j2) {
        b2a b2aVar = this.f;
        if (b2aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = b2aVar.c(j, j2) + b2aVar.d(j, j2);
        return (b2aVar.f(c, j) + b2aVar.h(c)) - b2aVar.i;
    }

    @Override // r73
    public final c59 w(long j) {
        return this.f.i(this, j);
    }

    @Override // oe9
    public final r73 b() {
        return this;
    }
}
