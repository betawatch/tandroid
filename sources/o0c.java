// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum o0c extends v1c {
    public o0c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        g0c g0cVar = v1c.X;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            fzbVar.c = g0cVar;
            return;
        }
        if (d == '/') {
            fzbVar.c = v1c.f0;
            return;
        }
        qzb qzbVar = v1c.a;
        if (d == '>') {
            fzbVar.k();
            fzbVar.c = qzbVar;
        } else if (d == 65535) {
            fzbVar.l(this);
            fzbVar.c = qzbVar;
        } else {
            fzbVar.m(this);
            wk1Var.q();
            fzbVar.c = g0cVar;
        }
    }
}
