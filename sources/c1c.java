// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum c1c extends v1c {
    public c1c() {
        super("AfterDoctypeName", 53);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        boolean j = wk1Var.j();
        qzb qzbVar = v1c.a;
        if (j) {
            fzbVar.l(this);
            fzbVar.j();
            fzbVar.c = qzbVar;
            return;
        }
        if (wk1Var.n('\t', '\n', '\r', '\f', ' ')) {
            wk1Var.a();
            return;
        }
        if (wk1Var.m('>')) {
            fzbVar.j();
            fzbVar.a(qzbVar);
        } else if (wk1Var.l("PUBLIC")) {
            fzbVar.c = v1c.s0;
        } else if (wk1Var.l("SYSTEM")) {
            fzbVar.c = v1c.y0;
        } else {
            fzbVar.m(this);
            fzbVar.a(v1c.D0);
        }
    }
}
