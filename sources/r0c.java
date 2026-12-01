// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum r0c extends v1c {
    public r0c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.k("--")) {
            fzbVar.n.s();
            fzbVar.c = v1c.i0;
        } else if (wk1Var.l("DOCTYPE")) {
            fzbVar.c = v1c.o0;
        } else if (wk1Var.k("[CDATA[")) {
            fzbVar.e();
            fzbVar.c = v1c.E0;
        } else {
            fzbVar.m(this);
            fzbVar.a(v1c.g0);
        }
    }
}
