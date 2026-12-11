// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sc6 {
    public final pc6 a;
    public final ilc b = new ilc(0.0f);
    public final ilc c = new ilc(0.0f);
    public final ilc d = new ilc(0.0f);
    public final ilc e = new ilc(0.0f);
    public final ilc f = new ilc(0.0f);
    public final ilc g = new ilc(0.0f);

    public sc6(tc6 tc6Var, pc6 pc6Var) {
        this.a = pc6Var;
    }

    public final void a(int i, boolean z) {
        ilc ilcVar = this.c;
        ilc ilcVar2 = this.b;
        if (z) {
            ilcVar2.c = i;
            ilcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            ilcVar2.d(i);
            ilcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
