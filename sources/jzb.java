// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum jzb extends v1c {
    public jzb() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(fzb fzbVar, wk1 wk1Var) {
        fzbVar.h("</".concat(fzbVar.h.toString()));
        wk1Var.q();
        fzbVar.c = v1c.c;
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            String e = wk1Var.e();
            fzbVar.i.y(e);
            fzbVar.h.append(e);
            return;
        }
        char d = wk1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (fzbVar.n()) {
                fzbVar.c = v1c.X;
                return;
            } else {
                e(fzbVar, wk1Var);
                return;
            }
        }
        if (d == '/') {
            if (fzbVar.n()) {
                fzbVar.c = v1c.f0;
                return;
            } else {
                e(fzbVar, wk1Var);
                return;
            }
        }
        if (d != '>') {
            e(fzbVar, wk1Var);
        } else if (!fzbVar.n()) {
            e(fzbVar, wk1Var);
        } else {
            fzbVar.k();
            fzbVar.c = v1c.a;
        }
    }
}
