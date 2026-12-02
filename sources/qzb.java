// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
