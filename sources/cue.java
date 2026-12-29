// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum cue extends wue {
    public cue() {
        super("DoctypeName", 52);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        xre xreVar = gseVar.m;
        if (yl1Var.o()) {
            xreVar.e.append(yl1Var.e());
            return;
        }
        char d = yl1Var.d();
        if (d == 0) {
            gseVar.m(this);
            xreVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            rse rseVar = wue.a;
            if (d == '>') {
                gseVar.j();
                gseVar.c = rseVar;
                return;
            } else if (d == 65535) {
                gseVar.l(this);
                gseVar.j();
                gseVar.c = rseVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                xreVar.e.append(d);
                return;
            }
        }
        gseVar.c = wue.u0;
    }
}
