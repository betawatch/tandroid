// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum iyb extends p0c {
    public iyb() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            zxbVar.d(false);
            zxbVar.c = p0c.I;
        } else {
            zxbVar.h("</");
            zxbVar.c = p0c.f;
        }
    }
}
