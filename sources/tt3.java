// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class tt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt3 b;
    public final /* synthetic */ wt3 c;

    public /* synthetic */ tt3(vt3 vt3Var, wt3 wt3Var, byte b) {
        this.a = b;
        this.b = vt3Var;
        this.c = wt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wt3 wt3Var = this.c;
        vt3 vt3Var = this.b;
        switch (b) {
            case 0:
                wt3Var.I(vt3Var.a, vt3Var.b);
                break;
            default:
                wt3Var.y(vt3Var.a, vt3Var.b);
                break;
        }
    }
}
