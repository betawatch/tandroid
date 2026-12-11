// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf1 b;

    public /* synthetic */ qf1(rf1 rf1Var, byte b) {
        this.a = b;
        this.b = rf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rf1 rf1Var = this.b;
        switch (b) {
            case 0:
                n51 n51Var = rf1Var.a;
                if (n51Var != null) {
                    n51Var.d.requestFocus();
                    am.H3(rf1Var.a.d);
                    break;
                }
                break;
            default:
                rf1Var.a0();
                break;
        }
    }
}
