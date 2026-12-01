// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
