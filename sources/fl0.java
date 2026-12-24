// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fl0 implements iha {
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

    @Override // iha
    public final boolean c() {
        return true;
    }

    @Override // iha
    public final boolean e() {
        return false;
    }

    @Override // iha
    public final hha f(long j) {
        kha khaVar = new kha(j, gl0.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new hha(khaVar, khaVar);
    }

    @Override // iha
    public final long h() {
        return this.b;
    }
}
