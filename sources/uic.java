// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class uic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vic b;

    public /* synthetic */ uic(vic vicVar, byte b) {
        this.a = b;
        this.b = vicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vic vicVar = this.b;
        switch (b) {
            case 0:
                vicVar.F = null;
                if (vicVar.G != -1) {
                    vicVar.H.getNotificationCenter().j(vicVar.G);
                    vicVar.G = -1;
                    break;
                }
                break;
            default:
                vicVar.F = null;
                if (vicVar.G != -1) {
                    vicVar.H.getNotificationCenter().j(vicVar.G);
                    vicVar.G = -1;
                    break;
                }
                break;
        }
    }
}
