// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum u3c extends a5c {
    public u3c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        v2c v2cVar = a5c.a;
        if (d == '>') {
            k2cVar.i.l = true;
            k2cVar.k();
            k2cVar.c = v2cVar;
        } else if (d == 65535) {
            k2cVar.l(this);
            k2cVar.c = v2cVar;
        } else {
            k2cVar.m(this);
            rl1Var.q();
            k2cVar.c = a5c.X;
        }
    }
}
