// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum d0c extends v1c {
    public d0c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        a0c a0cVar = v1c.S;
        if (d == 0) {
            fzbVar.m(this);
            fzbVar.f((char) 65533);
            fzbVar.c = a0cVar;
            return;
        }
        if (d == '-') {
            fzbVar.f(d);
            return;
        }
        if (d == '<') {
            fzbVar.f(d);
            fzbVar.c = v1c.V;
        } else if (d == '>') {
            fzbVar.f(d);
            fzbVar.c = v1c.f;
        } else if (d != 65535) {
            fzbVar.f(d);
            fzbVar.c = a0cVar;
        } else {
            fzbVar.l(this);
            fzbVar.c = v1c.a;
        }
    }
}
