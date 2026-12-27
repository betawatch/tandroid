// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class et9 extends gt9 implements gb3 {
    public final kha f;

    public et9(cx4 cx4Var, t06 t06Var, kha khaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(cx4Var, t06Var, khaVar, arrayList, arrayList2, arrayList3);
        this.f = khaVar;
    }

    @Override // gb3
    public final long C(long j, long j2) {
        kha khaVar = this.f;
        if (khaVar.f != null) {
            return -9223372036854775807L;
        }
        long c = khaVar.c(j, j2) + khaVar.d(j, j2);
        return (khaVar.f(c, j) + khaVar.h(c)) - khaVar.i;
    }

    @Override // gb3
    public final long C0(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // gb3
    public final dk9 N(long j) {
        return this.f.i(this, j);
    }

    @Override // gb3
    public final long R1() {
        return this.f.d;
    }

    @Override // gb3
    public final long Z1(long j) {
        return this.f.e(j);
    }

    @Override // gb3
    public final long b2(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // gb3
    public final long f(long j) {
        return this.f.h(j);
    }

    @Override // gb3
    public final long t(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // gb3
    public final boolean t1() {
        return this.f.j();
    }

    @Override // gb3
    public final long y(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // gt9
    public final gb3 b() {
        return this;
    }
}
