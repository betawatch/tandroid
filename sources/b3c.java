// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum b3c extends a5c {
    public b3c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            k2cVar.e();
            k2cVar.h.append(rl1Var.i());
            k2cVar.h("<" + rl1Var.i());
            k2cVar.a(a5c.R);
            return;
        }
        if (rl1Var.m('/')) {
            k2cVar.e();
            k2cVar.a(a5c.P);
        } else {
            k2cVar.f('<');
            k2cVar.c = a5c.L;
        }
    }
}
