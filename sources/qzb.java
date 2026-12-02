// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum qzb extends x1c {
    public qzb() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            hzbVar.d(false);
            hzbVar.c = x1c.I;
        } else {
            hzbVar.h("</");
            hzbVar.c = x1c.f;
        }
    }
}
