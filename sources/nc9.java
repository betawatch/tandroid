// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nc9 extends pc9 implements r53 {
    public final az9 f;

    public nc9(wo4 wo4Var, xp5 xp5Var, az9 az9Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(wo4Var, xp5Var, az9Var, arrayList, arrayList2, arrayList3);
        this.f = az9Var;
    }

    @Override // r53
    public final long T(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // r53
    public final long c(long j) {
        return this.f.h(j);
    }

    @Override // r53
    public final boolean e0() {
        return this.f.j();
    }

    @Override // r53
    public final long g0() {
        return this.f.d;
    }

    @Override // r53
    public final long h0(long j) {
        return this.f.e(j);
    }

    @Override // r53
    public final long j0(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // r53
    public final long l(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // r53
    public final long n(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // r53
    public final long p(long j, long j2) {
        az9 az9Var = this.f;
        if (az9Var.f != null) {
            return -9223372036854775807L;
        }
        long c = az9Var.c(j, j2) + az9Var.d(j, j2);
        return (az9Var.f(c, j) + az9Var.h(c)) - az9Var.i;
    }

    @Override // r53
    public final z39 s(long j) {
        return this.f.i(this, j);
    }

    @Override // pc9
    public final r53 b() {
        return this;
    }
}
