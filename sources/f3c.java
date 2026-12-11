// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum f3c extends a5c {
    public f3c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char i = rl1Var.i();
        if (i == 0) {
            k2cVar.m(this);
            rl1Var.a();
            k2cVar.f((char) 65533);
        } else if (i == '-') {
            k2cVar.f(i);
            k2cVar.a(a5c.T);
        } else if (i == '<') {
            k2cVar.f(i);
            k2cVar.a(a5c.V);
        } else if (i != 65535) {
            k2cVar.h(rl1Var.g('-', '<', 0));
        } else {
            k2cVar.l(this);
            k2cVar.c = a5c.a;
        }
    }
}
