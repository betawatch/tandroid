// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum m4c extends a5c {
    public m4c() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            k2cVar.c = a5c.x0;
            return;
        }
        if (d == '\"') {
            k2cVar.m(this);
            k2cVar.c = a5c.A0;
            return;
        }
        if (d == '\'') {
            k2cVar.m(this);
            k2cVar.c = a5c.B0;
            return;
        }
        v2c v2cVar = a5c.a;
        if (d == '>') {
            k2cVar.j();
            k2cVar.c = v2cVar;
        } else if (d != 65535) {
            k2cVar.m(this);
            k2cVar.c = a5c.D0;
        } else {
            k2cVar.l(this);
            k2cVar.j();
            k2cVar.c = v2cVar;
        }
    }
}
