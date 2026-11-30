// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum uyb extends p0c {
    public uyb() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char i = kk1Var.i();
        if (i == 0) {
            zxbVar.m(this);
            kk1Var.a();
            zxbVar.f((char) 65533);
        } else if (i == '-') {
            zxbVar.f(i);
            zxbVar.a(p0c.T);
        } else if (i == '<') {
            zxbVar.f(i);
            zxbVar.a(p0c.V);
        } else if (i != 65535) {
            zxbVar.h(kk1Var.g('-', '<', 0));
        } else {
            zxbVar.l(this);
            zxbVar.c = p0c.a;
        }
    }
}
