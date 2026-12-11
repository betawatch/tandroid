// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e88 implements ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i88 b;

    public /* synthetic */ e88(i88 i88Var, byte b) {
        this.a = b;
        this.b = i88Var;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        i88 i88Var = this.b;
        switch (b) {
            case 0:
                i88Var.c(true);
                i88Var.R.O1(null, 0, true);
                break;
            default:
                i88Var.c(true);
                i88Var.R.finishFragment();
                break;
        }
    }
}
