// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux4 b;

    public /* synthetic */ rx4(ux4 ux4Var, byte b) {
        this.a = b;
        this.b = ux4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ux4 ux4Var = this.b;
        switch (b) {
            case 0:
                ux4Var.dismiss();
                break;
            default:
                ux4Var.z0();
                break;
        }
    }
}
