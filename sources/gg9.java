// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gg9 extends ig9 implements v63 {
    public final k3a f;

    public gg9(qq4 qq4Var, vr5 vr5Var, k3a k3aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(qq4Var, vr5Var, k3aVar, arrayList, arrayList2, arrayList3);
        this.f = k3aVar;
    }

    @Override // v63
    public final boolean F() {
        return this.f.j();
    }

    @Override // v63
    public final long a(long j) {
        return this.f.h(j);
    }

    @Override // v63
    public final long g0() {
        return this.f.d;
    }

    @Override // v63
    public final long m(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // v63
    public final long n(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // v63
    public final long o(long j, long j2) {
        k3a k3aVar = this.f;
        if (k3aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = k3aVar.c(j, j2) + k3aVar.d(j, j2);
        return (k3aVar.f(c, j) + k3aVar.h(c)) - k3aVar.i;
    }

    @Override // v63
    public final long q0(long j) {
        return this.f.e(j);
    }

    @Override // v63
    public final n79 r(long j) {
        return this.f.i(this, j);
    }

    @Override // v63
    public final long r0(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // v63
    public final long y(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // ig9
    public final v63 c() {
        return this;
    }
}
