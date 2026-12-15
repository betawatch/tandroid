// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rla b;

    public /* synthetic */ qla(rla rlaVar, byte b) {
        this.a = b;
        this.b = rlaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rla rlaVar = this.b;
        switch (b) {
            case 0:
                if (rlaVar.x) {
                    rlaVar.d();
                    break;
                }
                break;
            default:
                rlaVar.invalidateSelf();
                break;
        }
    }
}
