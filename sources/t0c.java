// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
