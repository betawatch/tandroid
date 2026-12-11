// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum s2c extends a5c {
    public s2c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        if (d == '!') {
            k2cVar.h("<!");
            k2cVar.c = a5c.J;
        } else if (d == '/') {
            k2cVar.e();
            k2cVar.c = a5c.H;
        } else {
            k2cVar.h("<");
            rl1Var.q();
            k2cVar.c = a5c.f;
        }
    }
}
