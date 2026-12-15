// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l3c b;

    public /* synthetic */ d3c(l3c l3cVar, byte b) {
        this.a = b;
        this.b = l3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l3c l3cVar = this.b;
        switch (b) {
            case 0:
                l3cVar.b(false);
                break;
            case 1:
                l3cVar.c();
                break;
            default:
                l3cVar.b(false);
                break;
        }
    }
}
