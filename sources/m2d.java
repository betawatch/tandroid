// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2d b;

    public /* synthetic */ m2d(q2d q2dVar, byte b) {
        this.a = b;
        this.b = q2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q2d q2dVar = this.b;
        switch (b) {
            case 0:
                q2dVar.i();
                break;
            default:
                Runnable runnable = q2dVar.d0;
                q2dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
