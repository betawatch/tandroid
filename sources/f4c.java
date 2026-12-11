// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum f4c extends a5c {
    public f4c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        b2c b2cVar = k2cVar.m;
        boolean o = rl1Var.o();
        g4c g4cVar = a5c.q0;
        if (o) {
            b2cVar.s();
            k2cVar.c = g4cVar;
            return;
        }
        char d = rl1Var.d();
        if (d == 0) {
            k2cVar.m(this);
            b2cVar.s();
            b2cVar.e.append((char) 65533);
            k2cVar.c = g4cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                k2cVar.l(this);
                b2cVar.s();
                k2cVar.j();
                k2cVar.c = a5c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            b2cVar.s();
            b2cVar.e.append(d);
            k2cVar.c = g4cVar;
        }
    }
}
