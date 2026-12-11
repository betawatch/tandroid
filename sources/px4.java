// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class px4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx4 b;

    public /* synthetic */ px4(sx4 sx4Var, byte b) {
        this.a = b;
        this.b = sx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sx4 sx4Var = this.b;
        switch (b) {
            case 0:
                sx4Var.dismiss();
                break;
            default:
                sx4Var.z0();
                break;
        }
    }
}
