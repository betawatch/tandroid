// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum o3c extends a5c {
    public o3c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        s3c s3cVar = a5c.d0;
        if (d == 0) {
            k2cVar.m(this);
            k2cVar.i.v((char) 65533);
            k2cVar.c = s3cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                k2cVar.c = a5c.b0;
                return;
            }
            if (d != '`') {
                v2c v2cVar = a5c.a;
                if (d == 65535) {
                    k2cVar.l(this);
                    k2cVar.k();
                    k2cVar.c = v2cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    rl1Var.q();
                    k2cVar.c = s3cVar;
                    return;
                }
                if (d == '\'') {
                    k2cVar.c = a5c.c0;
                    return;
                }
                switch (d) {
                    case ru7.w0 /* 60 */:
                    case ru7.x0 /* 61 */:
                        break;
                    case ru7.y0 /* 62 */:
                        k2cVar.m(this);
                        k2cVar.k();
                        k2cVar.c = v2cVar;
                        break;
                    default:
                        rl1Var.q();
                        k2cVar.c = s3cVar;
                        break;
                }
                return;
            }
            k2cVar.m(this);
            k2cVar.i.v(d);
            k2cVar.c = s3cVar;
        }
    }
}
