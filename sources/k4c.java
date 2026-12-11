// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum k4c extends a5c {
    public k4c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        b2c b2cVar = k2cVar.m;
        char d = rl1Var.d();
        if (d == 0) {
            k2cVar.m(this);
            b2cVar.f.append((char) 65533);
            return;
        }
        if (d == '\"') {
            k2cVar.c = a5c.w0;
            return;
        }
        v2c v2cVar = a5c.a;
        if (d == '>') {
            k2cVar.m(this);
            k2cVar.j();
            k2cVar.c = v2cVar;
        } else {
            if (d != 65535) {
                b2cVar.f.append(d);
                return;
            }
            k2cVar.l(this);
            k2cVar.j();
            k2cVar.c = v2cVar;
        }
    }
}
