// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum c0c extends x1c {
    public c0c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i == 0) {
            hzbVar.m(this);
            wk1Var.a();
            hzbVar.f((char) 65533);
        } else if (i == '-') {
            hzbVar.f(i);
            hzbVar.a(x1c.T);
        } else if (i == '<') {
            hzbVar.f(i);
            hzbVar.a(x1c.V);
        } else if (i != 65535) {
            hzbVar.h(wk1Var.g('-', '<', 0));
        } else {
            hzbVar.l(this);
            hzbVar.c = x1c.a;
        }
    }
}
