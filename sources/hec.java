// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum hec extends hgc {
    public hec() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.j()) {
            rdcVar.l(this);
            rdcVar.c = hgc.a;
            return;
        }
        char d = mn1Var.d();
        fec fecVar = hgc.O;
        if (d == 0) {
            rdcVar.m(this);
            rdcVar.f((char) 65533);
            rdcVar.c = fecVar;
        } else {
            if (d == '-') {
                rdcVar.f(d);
                return;
            }
            if (d == '<') {
                rdcVar.c = hgc.R;
            } else if (d != '>') {
                rdcVar.f(d);
                rdcVar.c = fecVar;
            } else {
                rdcVar.f(d);
                rdcVar.c = hgc.f;
            }
        }
    }
}
