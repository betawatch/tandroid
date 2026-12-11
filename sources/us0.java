// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class us0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs0 b;

    public /* synthetic */ us0(zs0 zs0Var, byte b) {
        this.a = b;
        this.b = zs0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zs0 zs0Var = this.b;
        switch (b) {
            case 0:
                zs0Var.m0();
                break;
            default:
                zs0Var.getSendMessagesHelper().q0(gfa.b("/start", zs0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
