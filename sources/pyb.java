// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum pyb extends p0c {
    public pyb() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.j()) {
            zxbVar.l(this);
            zxbVar.c = p0c.a;
            return;
        }
        char d = kk1Var.d();
        nyb nybVar = p0c.L;
        if (d == 0) {
            zxbVar.m(this);
            zxbVar.f((char) 65533);
            zxbVar.c = nybVar;
        } else {
            if (d == '-') {
                zxbVar.f(d);
                return;
            }
            if (d == '<') {
                zxbVar.c = p0c.O;
            } else if (d != '>') {
                zxbVar.f(d);
                zxbVar.c = nybVar;
            } else {
                zxbVar.f(d);
                zxbVar.c = p0c.f;
            }
        }
    }
}
