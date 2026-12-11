// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum i3c extends a5c {
    public i3c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        f3c f3cVar = a5c.S;
        if (d == 0) {
            k2cVar.m(this);
            k2cVar.f((char) 65533);
            k2cVar.c = f3cVar;
            return;
        }
        if (d == '-') {
            k2cVar.f(d);
            return;
        }
        if (d == '<') {
            k2cVar.f(d);
            k2cVar.c = a5c.V;
        } else if (d == '>') {
            k2cVar.f(d);
            k2cVar.c = a5c.f;
        } else if (d != 65535) {
            k2cVar.f(d);
            k2cVar.c = f3cVar;
        } else {
            k2cVar.l(this);
            k2cVar.c = a5c.a;
        }
    }
}
