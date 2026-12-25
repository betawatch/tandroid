// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum oec extends hgc {
    public oec() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        mec mecVar = hgc.V;
        if (d == 0) {
            rdcVar.m(this);
            rdcVar.f((char) 65533);
            rdcVar.c = mecVar;
        } else if (d == '-') {
            rdcVar.f(d);
            rdcVar.c = hgc.X;
        } else if (d == '<') {
            rdcVar.f(d);
            rdcVar.c = hgc.Y;
        } else if (d != 65535) {
            rdcVar.f(d);
            rdcVar.c = mecVar;
        } else {
            rdcVar.l(this);
            rdcVar.c = hgc.a;
        }
    }
}
