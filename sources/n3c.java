// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum n3c extends a5c {
    public n3c() {
        super("AfterAttributeName", 35);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        m3c m3cVar = a5c.Y;
        if (d == 0) {
            k2cVar.m(this);
            k2cVar.i.u((char) 65533);
            k2cVar.c = m3cVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    k2cVar.c = a5c.f0;
                    return;
                }
                v2c v2cVar = a5c.a;
                if (d == 65535) {
                    k2cVar.l(this);
                    k2cVar.c = v2cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case ru7.w0 /* 60 */:
                        break;
                    case ru7.x0 /* 61 */:
                        k2cVar.c = a5c.a0;
                        break;
                    case ru7.y0 /* 62 */:
                        k2cVar.k();
                        k2cVar.c = v2cVar;
                        break;
                    default:
                        k2cVar.i.A();
                        rl1Var.q();
                        k2cVar.c = m3cVar;
                        break;
                }
                return;
            }
            k2cVar.m(this);
            k2cVar.i.A();
            k2cVar.i.u(d);
            k2cVar.c = m3cVar;
        }
    }
}
