// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc4 b;

    public /* synthetic */ cc4(oc4 oc4Var, byte b) {
        this.a = b;
        this.b = oc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oc4 oc4Var = this.b;
        switch (b) {
            case 0:
                oc4Var.C();
                break;
            default:
                oc4Var.requestLayout();
                break;
        }
    }
}
