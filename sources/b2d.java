// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f2d b;

    public /* synthetic */ b2d(f2d f2dVar, byte b) {
        this.a = b;
        this.b = f2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f2d f2dVar = this.b;
        switch (b) {
            case 0:
                f2dVar.i();
                break;
            default:
                Runnable runnable = f2dVar.d0;
                f2dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
