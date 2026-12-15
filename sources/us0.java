// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                zs0Var.getSendMessagesHelper().q0(rga.b("/start", zs0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
