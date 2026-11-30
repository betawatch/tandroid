// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum azb extends p0c {
    public azb() {
        super("BeforeAttributeName", 33);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        bzb bzbVar = p0c.Y;
        if (d == 0) {
            zxbVar.m(this);
            zxbVar.i.A();
            kk1Var.q();
            zxbVar.c = bzbVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    zxbVar.c = p0c.f0;
                    return;
                }
                kyb kybVar = p0c.a;
                if (d == 65535) {
                    zxbVar.l(this);
                    zxbVar.c = kybVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case lq7.w0 /* 60 */:
                    case lq7.x0 /* 61 */:
                        break;
                    case lq7.y0 /* 62 */:
                        zxbVar.k();
                        zxbVar.c = kybVar;
                        break;
                    default:
                        zxbVar.i.A();
                        kk1Var.q();
                        zxbVar.c = bzbVar;
                        break;
                }
                return;
            }
            zxbVar.m(this);
            zxbVar.i.A();
            zxbVar.i.u(d);
            zxbVar.c = bzbVar;
        }
    }
}
