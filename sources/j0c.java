// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum j0c extends x1c {
    public j0c() {
        super("AttributeName", 34);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        String h = wk1Var.h(x1c.H0);
        czb czbVar = hzbVar.i;
        String str = czbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        czbVar.g = h;
        char d = wk1Var.d();
        if (d == 0) {
            hzbVar.m(this);
            hzbVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    hzbVar.c = x1c.f0;
                    return;
                }
                szb szbVar = x1c.a;
                if (d == 65535) {
                    hzbVar.l(this);
                    hzbVar.c = szbVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case or7.w0 /* 60 */:
                            break;
                        case or7.x0 /* 61 */:
                            hzbVar.c = x1c.a0;
                            break;
                        case or7.y0 /* 62 */:
                            hzbVar.k();
                            hzbVar.c = szbVar;
                            break;
                        default:
                            hzbVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            hzbVar.m(this);
            hzbVar.i.u(d);
            return;
        }
        hzbVar.c = x1c.Z;
    }
}
