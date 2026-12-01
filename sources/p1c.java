// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum p1c extends v1c {
    public p1c() {
        super("BogusDoctype", 65);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        qzb qzbVar = v1c.a;
        if (d == '>') {
            fzbVar.j();
            fzbVar.c = qzbVar;
        } else {
            if (d != 65535) {
                return;
            }
            fzbVar.j();
            fzbVar.c = qzbVar;
        }
    }
}
