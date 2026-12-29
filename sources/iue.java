// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum iue extends wue {
    public iue() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            gseVar.c = wue.A0;
            return;
        }
        if (d == '\"') {
            gseVar.m(this);
            gseVar.c = wue.D0;
            return;
        }
        if (d == '\'') {
            gseVar.m(this);
            gseVar.c = wue.E0;
            return;
        }
        rse rseVar = wue.a;
        if (d == '>') {
            gseVar.j();
            gseVar.c = rseVar;
        } else if (d != 65535) {
            gseVar.m(this);
            gseVar.c = wue.G0;
        } else {
            gseVar.l(this);
            gseVar.j();
            gseVar.c = rseVar;
        }
    }
}
