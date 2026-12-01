// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bl8 extends cxb {
    public static final Object j = new Object();
    public final jw6 e;
    public final boolean f;
    public final boolean g;
    public final dw6 h;
    public final long i;

    public bl8(cl8 cl8Var) {
        this.e = cl8Var.u();
        this.f = cl8Var.c0();
        this.g = cl8Var.u0();
        this.h = cl8Var.P0() ? dw6.f : null;
        this.i = jhc.T(cl8Var.z());
    }

    @Override // cxb
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // cxb
    public final zwb f(int i, zwb zwbVar, boolean z) {
        da daVar = da.c;
        Object obj = j;
        zwbVar.h(obj, obj, 0, this.i, 0L, false);
        return zwbVar;
    }

    @Override // cxb
    public final int h() {
        return 1;
    }

    @Override // cxb
    public final Object l(int i) {
        return j;
    }

    @Override // cxb
    public final bxb m(int i, bxb bxbVar, long j2) {
        bxbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        bxbVar.j = false;
        return bxbVar;
    }

    @Override // cxb
    public final int o() {
        return 1;
    }
}
