// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oba b;

    public /* synthetic */ jba(oba obaVar, byte b) {
        this.a = b;
        this.b = obaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oba obaVar = this.b;
        switch (b) {
            case 0:
                obaVar.Y0(true);
                break;
            case 1:
                obaVar.d1(true, false);
                break;
            case 2:
                obaVar.T0();
                break;
            case 3:
                obaVar.d1(true, false);
                break;
            case 4:
                obaVar.d1(true, false);
                break;
            case 5:
                obaVar.d1(true, false);
                break;
            case 6:
                obaVar.V1.clear();
                obaVar.W1.clear();
                obaVar.dismiss();
                break;
            default:
                obaVar.dismiss();
                break;
        }
    }
}
