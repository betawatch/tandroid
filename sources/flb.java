// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class flb implements yg3 {
    @Override // yg3
    public final void a(zsb zsbVar, zsb zsbVar2, int i) {
        elb elbVar = new elb();
        uo6 uo6Var = (uo6) zsbVar.f;
        while (uo6Var != null && uo6Var != zsbVar2) {
            uo6 uo6Var2 = (uo6) uo6Var.f;
            elbVar.b(uo6Var);
            uo6Var = uo6Var2;
        }
        elbVar.g();
        uo6 uo6Var3 = (uo6) zsbVar.f;
        elbVar.f = uo6Var3;
        if (uo6Var3 != null) {
            uo6Var3.e = elbVar;
        }
        elbVar.e = zsbVar;
        zsbVar.f = elbVar;
        uo6 uo6Var4 = (uo6) zsbVar.b;
        elbVar.b = uo6Var4;
        if (((uo6) elbVar.f) == null) {
            uo6Var4.d = elbVar;
        }
    }

    @Override // yg3
    public final char b() {
        return '~';
    }

    @Override // yg3
    public final int c() {
        return 2;
    }

    @Override // yg3
    public final int d(xg3 xg3Var, xg3 xg3Var2) {
        return (xg3Var.g < 2 || xg3Var2.g < 2) ? 0 : 2;
    }

    @Override // yg3
    public final char e() {
        return '~';
    }
}
