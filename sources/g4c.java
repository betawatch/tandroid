// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum g4c extends a5c {
    public g4c() {
        super("DoctypeName", 52);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        b2c b2cVar = k2cVar.m;
        if (rl1Var.o()) {
            b2cVar.e.append(rl1Var.e());
            return;
        }
        char d = rl1Var.d();
        if (d == 0) {
            k2cVar.m(this);
            b2cVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            v2c v2cVar = a5c.a;
            if (d == '>') {
                k2cVar.j();
                k2cVar.c = v2cVar;
                return;
            } else if (d == 65535) {
                k2cVar.l(this);
                k2cVar.j();
                k2cVar.c = v2cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                b2cVar.e.append(d);
                return;
            }
        }
        k2cVar.c = a5c.r0;
    }
}
