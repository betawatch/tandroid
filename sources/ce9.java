// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ce9 extends ee9 implements s63 {
    public final t1a f;

    public ce9(ip4 ip4Var, op5 op5Var, t1a t1aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ip4Var, op5Var, t1aVar, arrayList, arrayList2, arrayList3);
        this.f = t1aVar;
    }

    @Override // s63
    public final long I(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // s63
    public final boolean R() {
        return this.f.j();
    }

    @Override // s63
    public final long V() {
        return this.f.d;
    }

    @Override // s63
    public final long Y(long j) {
        return this.f.e(j);
    }

    @Override // s63
    public final long a0(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // s63
    public final long f(long j) {
        return this.f.h(j);
    }

    @Override // s63
    public final long j(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // s63
    public final long r(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // s63
    public final long v(long j, long j2) {
        t1a t1aVar = this.f;
        if (t1aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = t1aVar.c(j, j2) + t1aVar.d(j, j2);
        return (t1aVar.f(c, j) + t1aVar.h(c)) - t1aVar.i;
    }

    @Override // s63
    public final v49 z(long j) {
        return this.f.i(this, j);
    }

    @Override // ee9
    public final s63 b() {
        return this;
    }
}
