// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw4 b;

    public /* synthetic */ dw4(gw4 gw4Var, byte b) {
        this.a = b;
        this.b = gw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gw4 gw4Var = this.b;
        switch (b) {
            case 0:
                gw4Var.dismiss();
                break;
            default:
                gw4Var.z0();
                break;
        }
    }
}
