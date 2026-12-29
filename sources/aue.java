// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum aue extends wue {
    public aue() {
        super("Doctype", 50);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        bue bueVar = wue.s0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            gseVar.c = bueVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                gseVar.m(this);
                gseVar.c = bueVar;
                return;
            }
            gseVar.l(this);
        }
        gseVar.m(this);
        gseVar.m.s();
        gseVar.j();
        gseVar.c = wue.a;
    }
}
