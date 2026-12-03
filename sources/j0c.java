// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum j0c extends q2c {
    public j0c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        if (kl1Var.o()) {
            a0cVar.d(false);
            a0cVar.c = q2c.I;
        } else {
            a0cVar.h("</");
            a0cVar.c = q2c.f;
        }
    }
}
