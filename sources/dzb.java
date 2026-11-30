// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum dzb extends p0c {
    public dzb() {
        super("BeforeAttributeValue", 36);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        hzb hzbVar = p0c.d0;
        if (d == 0) {
            zxbVar.m(this);
            zxbVar.i.v((char) 65533);
            zxbVar.c = hzbVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                zxbVar.c = p0c.b0;
                return;
            }
            if (d != '`') {
                kyb kybVar = p0c.a;
                if (d == 65535) {
                    zxbVar.l(this);
                    zxbVar.k();
                    zxbVar.c = kybVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    kk1Var.q();
                    zxbVar.c = hzbVar;
                    return;
                }
                if (d == '\'') {
                    zxbVar.c = p0c.c0;
                    return;
                }
                switch (d) {
                    case lq7.w0 /* 60 */:
                    case lq7.x0 /* 61 */:
                        break;
                    case lq7.y0 /* 62 */:
                        zxbVar.m(this);
                        zxbVar.k();
                        zxbVar.c = kybVar;
                        break;
                    default:
                        kk1Var.q();
                        zxbVar.c = hzbVar;
                        break;
                }
                return;
            }
            zxbVar.m(this);
            zxbVar.i.v(d);
            zxbVar.c = hzbVar;
        }
    }
}
