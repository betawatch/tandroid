// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum i3c extends m4c {
    public i3c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.k("--")) {
            w1cVar.n.s();
            w1cVar.c = m4c.i0;
        } else if (pl1Var.l("DOCTYPE")) {
            w1cVar.c = m4c.o0;
        } else if (pl1Var.k("[CDATA[")) {
            w1cVar.e();
            w1cVar.c = m4c.E0;
        } else {
            w1cVar.m(this);
            w1cVar.a(m4c.g0);
        }
    }
}
