// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum m1c extends q2c {
    public m1c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        if (kl1Var.k("--")) {
            a0cVar.n.s();
            a0cVar.c = q2c.i0;
        } else if (kl1Var.l("DOCTYPE")) {
            a0cVar.c = q2c.o0;
        } else if (kl1Var.k("[CDATA[")) {
            a0cVar.e();
            a0cVar.c = q2c.E0;
        } else {
            a0cVar.m(this);
            a0cVar.a(q2c.g0);
        }
    }
}
