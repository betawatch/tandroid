// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum p2c extends q2c {
    public p2c() {
        super("EndTagOpen", 8);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        boolean j = kl1Var.j();
        l0c l0cVar = q2c.a;
        if (j) {
            a0cVar.l(this);
            a0cVar.h("</");
            a0cVar.c = l0cVar;
        } else if (kl1Var.o()) {
            a0cVar.d(false);
            a0cVar.c = q2c.r;
        } else if (kl1Var.m('>')) {
            a0cVar.m(this);
            a0cVar.a(l0cVar);
        } else {
            a0cVar.m(this);
            a0cVar.a(q2c.g0);
        }
    }
}
