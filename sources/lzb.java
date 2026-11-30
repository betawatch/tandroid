// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum lzb extends p0c {
    public lzb() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.k("--")) {
            zxbVar.n.s();
            zxbVar.c = p0c.i0;
        } else if (kk1Var.l("DOCTYPE")) {
            zxbVar.c = p0c.o0;
        } else if (kk1Var.k("[CDATA[")) {
            zxbVar.e();
            zxbVar.c = p0c.E0;
        } else {
            zxbVar.m(this);
            zxbVar.a(p0c.g0);
        }
    }
}
