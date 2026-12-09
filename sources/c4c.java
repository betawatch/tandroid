// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum c4c extends g5c {
    public c4c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.k("--")) {
            q2cVar.n.s();
            q2cVar.c = g5c.i0;
        } else if (ul1Var.l("DOCTYPE")) {
            q2cVar.c = g5c.o0;
        } else if (ul1Var.k("[CDATA[")) {
            q2cVar.e();
            q2cVar.c = g5c.E0;
        } else {
            q2cVar.m(this);
            q2cVar.a(g5c.g0);
        }
    }
}
