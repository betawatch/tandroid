// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uxb b;

    public /* synthetic */ ap4(uxb uxbVar, byte b) {
        this.a = b;
        this.b = uxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uxb uxbVar = this.b;
        switch (b) {
            case 0:
                ov7.e().k(ov7.y4, uxbVar, Boolean.TRUE, null, -1);
                break;
            default:
                uxbVar.r();
                break;
        }
    }
}
