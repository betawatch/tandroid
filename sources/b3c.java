// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum b3c extends f4c {
    public b3c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.k("--")) {
            p1cVar.n.s();
            p1cVar.c = f4c.i0;
        } else if (jl1Var.l("DOCTYPE")) {
            p1cVar.c = f4c.o0;
        } else if (jl1Var.k("[CDATA[")) {
            p1cVar.e();
            p1cVar.c = f4c.E0;
        } else {
            p1cVar.m(this);
            p1cVar.a(f4c.g0);
        }
    }
}
