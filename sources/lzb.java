// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum lzb extends x1c {
    public lzb() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(hzb hzbVar, wk1 wk1Var) {
        hzbVar.h("</".concat(hzbVar.h.toString()));
        wk1Var.q();
        hzbVar.c = x1c.c;
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            String e = wk1Var.e();
            hzbVar.i.y(e);
            hzbVar.h.append(e);
            return;
        }
        char d = wk1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (hzbVar.n()) {
                hzbVar.c = x1c.X;
                return;
            } else {
                e(hzbVar, wk1Var);
                return;
            }
        }
        if (d == '/') {
            if (hzbVar.n()) {
                hzbVar.c = x1c.f0;
                return;
            } else {
                e(hzbVar, wk1Var);
                return;
            }
        }
        if (d != '>') {
            e(hzbVar, wk1Var);
        } else if (!hzbVar.n()) {
            e(hzbVar, wk1Var);
        } else {
            hzbVar.k();
            hzbVar.c = x1c.a;
        }
    }
}
