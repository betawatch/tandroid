// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum t0c extends x1c {
    public t0c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.k("--")) {
            hzbVar.n.s();
            hzbVar.c = x1c.i0;
        } else if (wk1Var.l("DOCTYPE")) {
            hzbVar.c = x1c.o0;
        } else if (wk1Var.k("[CDATA[")) {
            hzbVar.e();
            hzbVar.c = x1c.E0;
        } else {
            hzbVar.m(this);
            hzbVar.a(x1c.g0);
        }
    }
}
