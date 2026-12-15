// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pe8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjb b;

    public /* synthetic */ pe8(rjb rjbVar, byte b) {
        this.a = b;
        this.b = rjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rjb rjbVar = this.b;
        switch (b) {
            case 0:
                rjbVar.dismiss();
                break;
            case 1:
                rjbVar.dismiss();
                break;
            default:
                rjbVar.onBackPressed();
                break;
        }
    }
}
