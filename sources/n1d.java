// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q1d b;

    public /* synthetic */ n1d(q1d q1dVar, byte b) {
        this.a = b;
        this.b = q1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q1d q1dVar = this.b;
        switch (b) {
            case 0:
                q1dVar.performClick();
                break;
            default:
                q1dVar.h.invalidate();
                q1dVar.n.invalidate();
                q1dVar.e.invalidate();
                break;
        }
    }
}
