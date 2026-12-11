// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class az7 implements dc1 {
    public final kt4 a;
    public final /* synthetic */ bz7 b;

    public az7(bz7 bz7Var, kt4 kt4Var) {
        this.b = bz7Var;
        this.a = kt4Var;
    }

    @Override // dc1
    public final void cancel() {
        bz7 bz7Var = this.b;
        jt jtVar = bz7Var.b;
        kt4 kt4Var = this.a;
        jtVar.remove(kt4Var);
        if (fx5.a(bz7Var.c, kt4Var)) {
            kt4Var.a();
            bz7Var.c = null;
        }
        kt4Var.b.remove(this);
        bv4 bv4Var = kt4Var.c;
        if (bv4Var != null) {
            bv4Var.invoke();
        }
        kt4Var.c = null;
    }
}
