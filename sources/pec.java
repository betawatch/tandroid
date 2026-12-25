// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum pec extends hgc {
    public pec() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        mec mecVar = hgc.V;
        if (d == 0) {
            rdcVar.m(this);
            rdcVar.f((char) 65533);
            rdcVar.c = mecVar;
            return;
        }
        if (d == '-') {
            rdcVar.f(d);
            return;
        }
        if (d == '<') {
            rdcVar.f(d);
            rdcVar.c = hgc.Y;
        } else if (d == '>') {
            rdcVar.f(d);
            rdcVar.c = hgc.f;
        } else if (d != 65535) {
            rdcVar.f(d);
            rdcVar.c = mecVar;
        } else {
            rdcVar.l(this);
            rdcVar.c = hgc.a;
        }
    }
}
