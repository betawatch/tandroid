// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class tl8 extends xxb {
    public static final Object j = new Object();
    public final cx6 e;
    public final boolean f;
    public final boolean g;
    public final ww6 h;
    public final long i;

    public tl8(ul8 ul8Var) {
        this.e = ul8Var.u();
        this.f = ul8Var.c0();
        this.g = ul8Var.u0();
        this.h = ul8Var.P0() ? ww6.f : null;
        this.i = hic.T(ul8Var.z());
    }

    @Override // xxb
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // xxb
    public final uxb f(int i, uxb uxbVar, boolean z) {
        ea eaVar = ea.c;
        Object obj = j;
        uxbVar.h(obj, obj, 0, this.i, 0L, false);
        return uxbVar;
    }

    @Override // xxb
    public final int h() {
        return 1;
    }

    @Override // xxb
    public final Object l(int i) {
        return j;
    }

    @Override // xxb
    public final wxb m(int i, wxb wxbVar, long j2) {
        wxbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        wxbVar.j = false;
        return wxbVar;
    }

    @Override // xxb
    public final int o() {
        return 1;
    }
}
