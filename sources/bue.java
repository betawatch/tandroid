// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum bue extends wue {
    public bue() {
        super("BeforeDoctypeName", 51);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        xre xreVar = gseVar.m;
        boolean o = yl1Var.o();
        cue cueVar = wue.t0;
        if (o) {
            xreVar.s();
            gseVar.c = cueVar;
            return;
        }
        char d = yl1Var.d();
        if (d == 0) {
            gseVar.m(this);
            xreVar.s();
            xreVar.e.append((char) 65533);
            gseVar.c = cueVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                gseVar.l(this);
                xreVar.s();
                gseVar.j();
                gseVar.c = wue.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            xreVar.s();
            xreVar.e.append(d);
            gseVar.c = cueVar;
        }
    }
}
