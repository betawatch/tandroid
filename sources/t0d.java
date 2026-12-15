// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u0d b;

    public /* synthetic */ t0d(u0d u0dVar, byte b) {
        this.a = b;
        this.b = u0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u0d u0dVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new t0d(u0dVar, (byte) 1));
                break;
            default:
                u0dVar.a();
                break;
        }
    }
}
