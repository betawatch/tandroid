// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum jec extends hgc {
    public jec() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (!mn1Var.o()) {
            rdcVar.h("</");
            rdcVar.c = hgc.O;
            return;
        }
        rdcVar.d(false);
        mdc mdcVar = rdcVar.i;
        char i = mn1Var.i();
        mdcVar.getClass();
        mdcVar.y(String.valueOf(i));
        rdcVar.h.append(mn1Var.i());
        rdcVar.a(hgc.T);
    }
}
