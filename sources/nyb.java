// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum nyb extends p0c {
    public nyb() {
        super("ScriptDataEscaped", 21);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.j()) {
            zxbVar.l(this);
            zxbVar.c = p0c.a;
            return;
        }
        char i = kk1Var.i();
        if (i == 0) {
            zxbVar.m(this);
            kk1Var.a();
            zxbVar.f((char) 65533);
        } else if (i == '-') {
            zxbVar.f('-');
            zxbVar.a(p0c.M);
        } else if (i != '<') {
            zxbVar.h(kk1Var.g('-', '<', 0));
        } else {
            zxbVar.a(p0c.O);
        }
    }
}
