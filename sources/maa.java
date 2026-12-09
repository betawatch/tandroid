// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class maa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ raa b;

    public /* synthetic */ maa(raa raaVar, byte b) {
        this.a = b;
        this.b = raaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        raa raaVar = this.b;
        switch (b) {
            case 0:
                raaVar.Y0(true);
                break;
            case 1:
                raaVar.d1(true, false);
                break;
            case 2:
                raaVar.T0();
                break;
            case 3:
                raaVar.d1(true, false);
                break;
            case 4:
                raaVar.d1(true, false);
                break;
            case 5:
                raaVar.d1(true, false);
                break;
            case 6:
                raaVar.V1.clear();
                raaVar.W1.clear();
                raaVar.dismiss();
                break;
            default:
                raaVar.dismiss();
                break;
        }
    }
}
