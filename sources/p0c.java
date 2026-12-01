// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum p0c extends v1c {
    public p0c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        qzb qzbVar = v1c.a;
        if (d == '>') {
            fzbVar.i.l = true;
            fzbVar.k();
            fzbVar.c = qzbVar;
        } else if (d == 65535) {
            fzbVar.l(this);
            fzbVar.c = qzbVar;
        } else {
            fzbVar.m(this);
            wk1Var.q();
            fzbVar.c = v1c.X;
        }
    }
}
