// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum ryb extends p0c {
    public ryb() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (!kk1Var.o()) {
            zxbVar.h("</");
            zxbVar.c = p0c.L;
            return;
        }
        zxbVar.d(false);
        uxb uxbVar = zxbVar.i;
        char i = kk1Var.i();
        uxbVar.getClass();
        uxbVar.y(String.valueOf(i));
        zxbVar.h.append(kk1Var.i());
        zxbVar.a(p0c.Q);
    }
}
