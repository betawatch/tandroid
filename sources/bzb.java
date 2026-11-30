// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum bzb extends p0c {
    public bzb() {
        super("AttributeName", 34);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        String h = kk1Var.h(p0c.H0);
        uxb uxbVar = zxbVar.i;
        String str = uxbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        uxbVar.g = h;
        char d = kk1Var.d();
        if (d == 0) {
            zxbVar.m(this);
            zxbVar.i.u((char) 65533);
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
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case lq7.w0 /* 60 */:
                            break;
                        case lq7.x0 /* 61 */:
                            zxbVar.c = p0c.a0;
                            break;
                        case lq7.y0 /* 62 */:
                            zxbVar.k();
                            zxbVar.c = kybVar;
                            break;
                        default:
                            zxbVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            zxbVar.m(this);
            zxbVar.i.u(d);
            return;
        }
        zxbVar.c = p0c.Z;
    }
}
