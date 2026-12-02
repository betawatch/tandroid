// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public enum i0c extends x1c {
    public i0c() {
        super("BeforeAttributeName", 33);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        j0c j0cVar = x1c.Y;
        if (d == 0) {
            hzbVar.m(this);
            hzbVar.i.A();
            wk1Var.q();
            hzbVar.c = j0cVar;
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
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case or7.w0 /* 60 */:
                    case or7.x0 /* 61 */:
                        break;
                    case or7.y0 /* 62 */:
                        hzbVar.k();
                        hzbVar.c = szbVar;
                        break;
                    default:
                        hzbVar.i.A();
                        wk1Var.q();
                        hzbVar.c = j0cVar;
                        break;
                }
                return;
            }
            hzbVar.m(this);
            hzbVar.i.A();
            hzbVar.i.u(d);
            hzbVar.c = j0cVar;
        }
    }
}
