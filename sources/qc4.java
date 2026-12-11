// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc4 b;

    public /* synthetic */ qc4(vc4 vc4Var, byte b) {
        this.a = b;
        this.b = vc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        vc4 vc4Var = this.b;
        switch (b) {
            case 0:
                vc4Var.U = false;
                vc4Var.T = true;
                vc4Var.g();
                break;
            default:
                vc4Var.post(new qc4(vc4Var, b2));
                break;
        }
    }
}
