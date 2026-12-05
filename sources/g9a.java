// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l9a b;

    public /* synthetic */ g9a(l9a l9aVar, byte b) {
        this.a = b;
        this.b = l9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l9a l9aVar = this.b;
        switch (b) {
            case 0:
                l9aVar.Y0(true);
                break;
            case 1:
                l9aVar.d1(true, false);
                break;
            case 2:
                l9aVar.T0();
                break;
            case 3:
                l9aVar.d1(true, false);
                break;
            case 4:
                l9aVar.d1(true, false);
                break;
            case 5:
                l9aVar.d1(true, false);
                break;
            case 6:
                l9aVar.V1.clear();
                l9aVar.W1.clear();
                l9aVar.dismiss();
                break;
            default:
                l9aVar.dismiss();
                break;
        }
    }
}
