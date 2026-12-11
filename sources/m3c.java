// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum m3c extends a5c {
    public m3c() {
        super("AttributeName", 34);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        String h = rl1Var.h(a5c.H0);
        f2c f2cVar = k2cVar.i;
        String str = f2cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        f2cVar.g = h;
        char d = rl1Var.d();
        if (d == 0) {
            k2cVar.m(this);
            k2cVar.i.u((char) 65533);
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
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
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
                            k2cVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            k2cVar.m(this);
            k2cVar.i.u(d);
            return;
        }
        k2cVar.c = a5c.Z;
    }
}
