// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum que extends wue {
    public que() {
        super("BogusDoctype", 65);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        rse rseVar = wue.a;
        if (d == '>') {
            gseVar.j();
            gseVar.c = rseVar;
        } else {
            if (d != 65535) {
                return;
            }
            gseVar.j();
            gseVar.c = rseVar;
        }
    }
}
