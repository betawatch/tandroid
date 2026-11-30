// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum nyb extends izb {
    public nyb() {
        super("BeforeDoctypeName", 51);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        jwb jwbVar = swbVar.m;
        boolean o = kk1Var.o();
        oyb oybVar = izb.q0;
        if (o) {
            jwbVar.s();
            swbVar.c = oybVar;
            return;
        }
        char d = kk1Var.d();
        if (d == 0) {
            swbVar.m(this);
            jwbVar.s();
            jwbVar.e.append((char) 65533);
            swbVar.c = oybVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                swbVar.l(this);
                jwbVar.s();
                swbVar.j();
                swbVar.c = izb.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            jwbVar.s();
            jwbVar.e.append(d);
            swbVar.c = oybVar;
        }
    }
}
