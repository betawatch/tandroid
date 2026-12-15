// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rba b;

    public /* synthetic */ mba(rba rbaVar, byte b) {
        this.a = b;
        this.b = rbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rba rbaVar = this.b;
        switch (b) {
            case 0:
                rbaVar.Y0(true);
                break;
            case 1:
                rbaVar.d1(true, false);
                break;
            case 2:
                rbaVar.T0();
                break;
            case 3:
                rbaVar.d1(true, false);
                break;
            case 4:
                rbaVar.d1(true, false);
                break;
            case 5:
                rbaVar.d1(true, false);
                break;
            case 6:
                rbaVar.V1.clear();
                rbaVar.W1.clear();
                rbaVar.dismiss();
                break;
            default:
                rbaVar.dismiss();
                break;
        }
    }
}
