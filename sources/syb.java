// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum syb extends izb {
    public syb() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        jwb jwbVar = swbVar.m;
        char d = kk1Var.d();
        if (d == 0) {
            swbVar.m(this);
            jwbVar.f.append((char) 65533);
            return;
        }
        if (d == '\"') {
            swbVar.c = izb.w0;
            return;
        }
        dxb dxbVar = izb.a;
        if (d == '>') {
            swbVar.m(this);
            swbVar.j();
            swbVar.c = dxbVar;
        } else {
            if (d != 65535) {
                jwbVar.f.append(d);
                return;
            }
            swbVar.l(this);
            swbVar.j();
            swbVar.c = dxbVar;
        }
    }
}
