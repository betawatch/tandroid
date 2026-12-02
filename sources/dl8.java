// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class dl8 extends exb {
    public static final Object j = new Object();
    public final iw6 e;
    public final boolean f;
    public final boolean g;
    public final cw6 h;
    public final long i;

    public dl8(el8 el8Var) {
        this.e = el8Var.u();
        this.f = el8Var.c0();
        this.g = el8Var.u0();
        this.h = el8Var.P0() ? cw6.f : null;
        this.i = mhc.T(el8Var.z());
    }

    @Override // exb
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // exb
    public final bxb f(int i, bxb bxbVar, boolean z) {
        da daVar = da.c;
        Object obj = j;
        bxbVar.h(obj, obj, 0, this.i, 0L, false);
        return bxbVar;
    }

    @Override // exb
    public final int h() {
        return 1;
    }

    @Override // exb
    public final Object l(int i) {
        return j;
    }

    @Override // exb
    public final dxb m(int i, dxb dxbVar, long j2) {
        dxbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        dxbVar.j = false;
        return dxbVar;
    }

    @Override // exb
    public final int o() {
        return 1;
    }
}
