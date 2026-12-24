// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum p8c extends t9c {
    public p8c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.k("--")) {
            d7cVar.n.s();
            d7cVar.c = t9c.i0;
        } else if (rl1Var.l("DOCTYPE")) {
            d7cVar.c = t9c.o0;
        } else if (rl1Var.k("[CDATA[")) {
            d7cVar.e();
            d7cVar.c = t9c.E0;
        } else {
            d7cVar.m(this);
            d7cVar.a(t9c.g0);
        }
    }
}
