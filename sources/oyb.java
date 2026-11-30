// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum oyb extends izb {
    public oyb() {
        super("DoctypeName", 52);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        jwb jwbVar = swbVar.m;
        if (kk1Var.o()) {
            jwbVar.e.append(kk1Var.e());
            return;
        }
        char d = kk1Var.d();
        if (d == 0) {
            swbVar.m(this);
            jwbVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            dxb dxbVar = izb.a;
            if (d == '>') {
                swbVar.j();
                swbVar.c = dxbVar;
                return;
            } else if (d == 65535) {
                swbVar.l(this);
                swbVar.j();
                swbVar.c = dxbVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                jwbVar.e.append(d);
                return;
            }
        }
        swbVar.c = izb.r0;
    }
}
