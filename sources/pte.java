// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum pte extends wue {
    public pte() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        hte hteVar = wue.a0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            gseVar.c = hteVar;
            return;
        }
        if (d == '/') {
            gseVar.c = wue.i0;
            return;
        }
        rse rseVar = wue.a;
        if (d == '>') {
            gseVar.k();
            gseVar.c = rseVar;
        } else if (d == 65535) {
            gseVar.l(this);
            gseVar.c = rseVar;
        } else {
            gseVar.m(this);
            yl1Var.q();
            gseVar.c = hteVar;
        }
    }
}
