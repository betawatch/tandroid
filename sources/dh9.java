// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class dh9 extends fh9 implements j83 {
    public final t4a f;

    public dh9(er4 er4Var, ks5 ks5Var, t4a t4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(er4Var, ks5Var, t4aVar, arrayList, arrayList2, arrayList3);
        this.f = t4aVar;
    }

    @Override // j83
    public final boolean H() {
        return this.f.j();
    }

    @Override // j83
    public final long Q() {
        return this.f.d;
    }

    @Override // j83
    public final long W(long j) {
        return this.f.e(j);
    }

    @Override // j83
    public final long Y(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // j83
    public final long f(long j) {
        return this.f.h(j);
    }

    @Override // j83
    public final long k(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // j83
    public final long l(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // j83
    public final long o(long j, long j2) {
        t4a t4aVar = this.f;
        if (t4aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = t4aVar.c(j, j2) + t4aVar.d(j, j2);
        return (t4aVar.f(c, j) + t4aVar.h(c)) - t4aVar.i;
    }

    @Override // j83
    public final x79 v(long j) {
        return this.f.i(this, j);
    }

    @Override // j83
    public final long w(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // fh9
    public final j83 b() {
        return this;
    }
}
