// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vva b;

    public /* synthetic */ tva(vva vvaVar, byte b) {
        this.a = b;
        this.b = vvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vva vvaVar = this.b;
        switch (b) {
            case 0:
                vvaVar.W0 = false;
                if (!vvaVar.Z0 && vvaVar.X0) {
                    vvaVar.y(true);
                    break;
                }
                break;
            case 1:
                vvaVar.W0 = false;
                break;
            case 2:
                vvaVar.Z0 = false;
                if (!vvaVar.W0 && vvaVar.X0) {
                    vvaVar.y(true);
                    break;
                }
                break;
            default:
                vvaVar.Z0 = false;
                break;
        }
    }
}
