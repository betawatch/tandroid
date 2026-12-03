// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum i0c extends q2c {
    public i0c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
        if (d == '!') {
            a0cVar.h("<!");
            a0cVar.c = q2c.J;
        } else if (d == '/') {
            a0cVar.e();
            a0cVar.c = q2c.H;
        } else {
            a0cVar.h("<");
            kl1Var.q();
            a0cVar.c = q2c.f;
        }
    }
}
