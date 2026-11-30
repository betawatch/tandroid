// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ avb b;

    public /* synthetic */ rub(avb avbVar, byte b) {
        this.a = b;
        this.b = avbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        avb avbVar = this.b;
        switch (b) {
            case 0:
                yub yubVar = avbVar.N;
                if (yubVar != null) {
                    long j = yubVar.a;
                    if (j > 0) {
                        avbVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                uub uubVar = avbVar.a;
                if (uubVar != null) {
                    uubVar.S1();
                    break;
                }
                break;
            default:
                uub uubVar2 = avbVar.a;
                if (uubVar2 != null) {
                    uubVar2.V();
                    break;
                }
                break;
        }
    }
}
