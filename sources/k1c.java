// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum k1c extends v1c {
    public k1c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            fzbVar.c = v1c.z0;
            return;
        }
        if (d == '\"') {
            fzbVar.m(this);
            fzbVar.c = v1c.A0;
            return;
        }
        if (d == '\'') {
            fzbVar.m(this);
            fzbVar.c = v1c.B0;
            return;
        }
        qzb qzbVar = v1c.a;
        if (d == '>') {
            fzbVar.m(this);
            fzbVar.j();
            fzbVar.c = qzbVar;
        } else if (d != 65535) {
            fzbVar.m(this);
            fzbVar.j();
        } else {
            fzbVar.l(this);
            fzbVar.j();
            fzbVar.c = qzbVar;
        }
    }
}
