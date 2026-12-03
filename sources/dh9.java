// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dh9 extends fh9 implements i83 {
    public final t4a f;

    public dh9(dr4 dr4Var, js5 js5Var, t4a t4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(dr4Var, js5Var, t4aVar, arrayList, arrayList2, arrayList3);
        this.f = t4aVar;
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
        t4a t4aVar = this.f;
        if (t4aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = t4aVar.c(j, j2) + t4aVar.d(j, j2);
        return (t4aVar.f(c, j) + t4aVar.h(c)) - t4aVar.i;
    }

    @Override // i83
    public final x79 v(long j) {
        return this.f.i(this, j);
    }

    @Override // i83
    public final long w(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // fh9
    public final i83 b() {
        return this;
    }
}
