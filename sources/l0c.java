// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum l0c extends x1c {
    public l0c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        p0c p0cVar = x1c.d0;
        if (d == 0) {
            hzbVar.m(this);
            hzbVar.i.v((char) 65533);
            hzbVar.c = p0cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                hzbVar.c = x1c.b0;
                return;
            }
            if (d != '`') {
                szb szbVar = x1c.a;
                if (d == 65535) {
                    hzbVar.l(this);
                    hzbVar.k();
                    hzbVar.c = szbVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    wk1Var.q();
                    hzbVar.c = p0cVar;
                    return;
                }
                if (d == '\'') {
                    hzbVar.c = x1c.c0;
                    return;
                }
                switch (d) {
                    case or7.w0 /* 60 */:
                    case or7.x0 /* 61 */:
                        break;
                    case or7.y0 /* 62 */:
                        hzbVar.m(this);
                        hzbVar.k();
                        hzbVar.c = szbVar;
                        break;
                    default:
                        wk1Var.q();
                        hzbVar.c = p0cVar;
                        break;
                }
                return;
            }
            hzbVar.m(this);
            hzbVar.i.v(d);
            hzbVar.c = p0cVar;
        }
    }
}
