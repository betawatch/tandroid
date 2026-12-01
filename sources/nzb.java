// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum nzb extends v1c {
    public nzb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d == '!') {
            fzbVar.h("<!");
            fzbVar.c = v1c.J;
        } else if (d == '/') {
            fzbVar.e();
            fzbVar.c = v1c.H;
        } else {
            fzbVar.h("<");
            wk1Var.q();
            fzbVar.c = v1c.f;
        }
    }
}
