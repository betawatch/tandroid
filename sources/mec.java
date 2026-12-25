// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum mec extends hgc {
    public mec() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char i = mn1Var.i();
        if (i == 0) {
            rdcVar.m(this);
            mn1Var.a();
            rdcVar.f((char) 65533);
        } else if (i == '-') {
            rdcVar.f(i);
            rdcVar.a(hgc.W);
        } else if (i == '<') {
            rdcVar.f(i);
            rdcVar.a(hgc.Y);
        } else if (i != 65535) {
            rdcVar.h(mn1Var.g('-', '<', 0));
        } else {
            rdcVar.l(this);
            rdcVar.c = hgc.a;
        }
    }
}
