// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o2d b;

    public /* synthetic */ k2d(o2d o2dVar, byte b) {
        this.a = b;
        this.b = o2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o2d o2dVar = this.b;
        switch (b) {
            case 0:
                o2dVar.i();
                break;
            default:
                Runnable runnable = o2dVar.d0;
                o2dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
