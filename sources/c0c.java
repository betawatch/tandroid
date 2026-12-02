// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
