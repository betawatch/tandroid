// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum due extends wue {
    public due() {
        super("AfterDoctypeName", 53);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        boolean j = yl1Var.j();
        rse rseVar = wue.a;
        if (j) {
            gseVar.l(this);
            gseVar.j();
            gseVar.c = rseVar;
            return;
        }
        if (yl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            yl1Var.a();
            return;
        }
        if (yl1Var.m('>')) {
            gseVar.j();
            gseVar.a(rseVar);
        } else if (yl1Var.l("PUBLIC")) {
            gseVar.c = wue.v0;
        } else if (yl1Var.l("SYSTEM")) {
            gseVar.c = wue.B0;
        } else {
            gseVar.m(this);
            gseVar.a(wue.G0);
        }
    }
}
