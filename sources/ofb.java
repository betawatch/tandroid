// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ofb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfb b;

    public /* synthetic */ ofb(rfb rfbVar, byte b) {
        this.a = b;
        this.b = rfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rfb rfbVar = this.b;
        switch (b) {
            case 0:
                rfbVar.u = false;
                rfbVar.w = true;
                ov7.f(rfbVar.c).k(ov7.C5, rfbVar, Boolean.FALSE);
                break;
            case 1:
                rfbVar.z = false;
                break;
            case 2:
                rfbVar.k.clear();
                rfbVar.d(true);
                break;
            default:
                ov7.f(rfbVar.c).k(ov7.C5, rfbVar);
                break;
        }
    }
}
