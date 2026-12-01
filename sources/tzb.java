// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum tzb extends v1c {
    public tzb() {
        super("ScriptDataEscaped", 21);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.j()) {
            fzbVar.l(this);
            fzbVar.c = v1c.a;
            return;
        }
        char i = wk1Var.i();
        if (i == 0) {
            fzbVar.m(this);
            wk1Var.a();
            fzbVar.f((char) 65533);
        } else if (i == '-') {
            fzbVar.f('-');
            fzbVar.a(v1c.M);
        } else if (i != '<') {
            fzbVar.h(wk1Var.g('-', '<', 0));
        } else {
            fzbVar.a(v1c.O);
        }
    }
}
