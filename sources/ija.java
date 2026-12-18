// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ija implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nja b;

    public /* synthetic */ ija(nja njaVar, byte b) {
        this.a = b;
        this.b = njaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nja njaVar = this.b;
        switch (b) {
            case 0:
                njaVar.Y0(true);
                break;
            case 1:
                njaVar.d1(true, false);
                break;
            case 2:
                njaVar.T0();
                break;
            case 3:
                njaVar.d1(true, false);
                break;
            case 4:
                njaVar.d1(true, false);
                break;
            case 5:
                njaVar.d1(true, false);
                break;
            case 6:
                njaVar.Y1.clear();
                njaVar.Z1.clear();
                njaVar.dismiss();
                break;
            default:
                njaVar.dismiss();
                break;
        }
    }
}
