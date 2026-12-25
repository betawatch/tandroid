// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fl0 implements iga {
    public final hl0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public fl0(hl0 hl0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = hl0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // iga
    public final boolean c() {
        return true;
    }

    @Override // iga
    public final boolean e() {
        return false;
    }

    @Override // iga
    public final hga f(long j) {
        kga kgaVar = new kga(j, gl0.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new hga(kgaVar, kgaVar);
    }

    @Override // iga
    public final long h() {
        return this.b;
    }
}
