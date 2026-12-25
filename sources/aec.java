// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum aec extends hgc {
    public aec() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.o()) {
            rdcVar.d(false);
            rdcVar.c = hgc.L;
        } else {
            rdcVar.h("</");
            rdcVar.c = hgc.f;
        }
    }
}
