// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum o0c extends p0c {
    public o0c() {
        super("EndTagOpen", 8);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        boolean j = kk1Var.j();
        kyb kybVar = p0c.a;
        if (j) {
            zxbVar.l(this);
            zxbVar.h("</");
            zxbVar.c = kybVar;
        } else if (kk1Var.o()) {
            zxbVar.d(false);
            zxbVar.c = p0c.r;
        } else if (kk1Var.m('>')) {
            zxbVar.m(this);
            zxbVar.a(kybVar);
        } else {
            zxbVar.m(this);
            zxbVar.a(p0c.g0);
        }
    }
}
