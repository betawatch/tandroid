// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ow8 extends lbc {
    public static final Object j = new Object();
    public final d67 e;
    public final boolean f;
    public final boolean g;
    public final x57 h;
    public final long i;

    public ow8(pw8 pw8Var) {
        this.e = pw8Var.u();
        this.f = pw8Var.c0();
        this.g = pw8Var.u0();
        this.h = pw8Var.P0() ? x57.f : null;
        this.i = swc.X(pw8Var.z());
    }

    @Override // lbc
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // lbc
    public final ibc f(int i, ibc ibcVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        ibcVar.h(obj, obj, 0, this.i, 0L, false);
        return ibcVar;
    }

    @Override // lbc
    public final int h() {
        return 1;
    }

    @Override // lbc
    public final Object l(int i) {
        return j;
    }

    @Override // lbc
    public final kbc m(int i, kbc kbcVar, long j2) {
        kbcVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        kbcVar.j = false;
        return kbcVar;
    }

    @Override // lbc
    public final int o() {
        return 1;
    }
}
