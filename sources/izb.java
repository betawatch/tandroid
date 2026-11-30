// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum izb extends p0c {
    public izb() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        azb azbVar = p0c.X;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            zxbVar.c = azbVar;
            return;
        }
        if (d == '/') {
            zxbVar.c = p0c.f0;
            return;
        }
        kyb kybVar = p0c.a;
        if (d == '>') {
            zxbVar.k();
            zxbVar.c = kybVar;
        } else if (d == 65535) {
            zxbVar.l(this);
            zxbVar.c = kybVar;
        } else {
            zxbVar.m(this);
            kk1Var.q();
            zxbVar.c = azbVar;
        }
    }
}
