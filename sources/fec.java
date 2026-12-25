// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum fec extends hgc {
    public fec() {
        super("ScriptDataEscaped", 21);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.j()) {
            rdcVar.l(this);
            rdcVar.c = hgc.a;
            return;
        }
        char i = mn1Var.i();
        if (i == 0) {
            rdcVar.m(this);
            mn1Var.a();
            rdcVar.f((char) 65533);
        } else if (i == '-') {
            rdcVar.f('-');
            rdcVar.a(hgc.P);
        } else if (i != '<') {
            rdcVar.h(mn1Var.g('-', '<', 0));
        } else {
            rdcVar.a(hgc.R);
        }
    }
}
