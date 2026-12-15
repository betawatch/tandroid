// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dxa b;

    public /* synthetic */ bxa(dxa dxaVar, byte b) {
        this.a = b;
        this.b = dxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dxa dxaVar = this.b;
        switch (b) {
            case 0:
                dxaVar.W0 = false;
                if (!dxaVar.Z0 && dxaVar.X0) {
                    dxaVar.y(true);
                    break;
                }
                break;
            case 1:
                dxaVar.W0 = false;
                break;
            case 2:
                dxaVar.Z0 = false;
                if (!dxaVar.W0 && dxaVar.X0) {
                    dxaVar.y(true);
                    break;
                }
                break;
            default:
                dxaVar.Z0 = false;
                break;
        }
    }
}
