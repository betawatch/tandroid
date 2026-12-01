// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum ozb extends v1c {
    public ozb() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            fzbVar.d(false);
            fzbVar.c = v1c.I;
        } else {
            fzbVar.h("</");
            fzbVar.c = v1c.f;
        }
    }
}
