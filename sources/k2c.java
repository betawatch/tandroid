// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum k2c extends q2c {
    public k2c() {
        super("BogusDoctype", 65);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.j();
            a0cVar.c = l0cVar;
        } else {
            if (d != 65535) {
                return;
            }
            a0cVar.j();
            a0cVar.c = l0cVar;
        }
    }
}
