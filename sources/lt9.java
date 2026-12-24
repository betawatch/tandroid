// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lt9 extends nt9 implements ob3 {
    public final sha f;

    public lt9(ix4 ix4Var, b16 b16Var, sha shaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ix4Var, b16Var, shaVar, arrayList, arrayList2, arrayList3);
        this.f = shaVar;
    }

    @Override // ob3
    public final long B0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // ob3
    public final long K(long j, long j2) {
        sha shaVar = this.f;
        if (shaVar.f != null) {
            return -9223372036854775807L;
        }
        long c = shaVar.c(j, j2) + shaVar.d(j, j2);
        return (shaVar.f(c, j) + shaVar.h(c)) - shaVar.i;
    }

    @Override // ob3
    public final ik9 M(long j) {
        return this.f.i(this, j);
    }

    @Override // ob3
    public final long O1() {
        return this.f.d;
    }

    @Override // ob3
    public final long W1(long j) {
        return this.f.e(j);
    }

    @Override // ob3
    public final long Y1(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // ob3
    public final long d(long j) {
        return this.f.h(j);
    }

    @Override // ob3
    public final long l(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // ob3
    public final long u(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // ob3
    public final boolean w1() {
        return this.f.j();
    }

    @Override // nt9
    public final ob3 b() {
        return this;
    }
}
