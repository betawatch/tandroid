// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ccb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dcb b;

    public /* synthetic */ ccb(dcb dcbVar, byte b) {
        this.a = b;
        this.b = dcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dcb dcbVar = this.b;
        switch (b) {
            case 0:
                dcbVar.b();
                break;
            default:
                dcbVar.b();
                break;
        }
    }
}
