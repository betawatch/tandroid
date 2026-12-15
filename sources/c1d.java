// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f1d b;

    public /* synthetic */ c1d(f1d f1dVar, byte b) {
        this.a = b;
        this.b = f1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f1d f1dVar = this.b;
        switch (b) {
            case 0:
                f1dVar.performClick();
                break;
            default:
                f1dVar.h.invalidate();
                f1dVar.n.invalidate();
                f1dVar.e.invalidate();
                break;
        }
    }
}
