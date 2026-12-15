// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o1d b;

    public /* synthetic */ l1d(o1d o1dVar, byte b) {
        this.a = b;
        this.b = o1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o1d o1dVar = this.b;
        switch (b) {
            case 0:
                o1dVar.performClick();
                break;
            default:
                o1dVar.h.invalidate();
                o1dVar.n.invalidate();
                o1dVar.e.invalidate();
                break;
        }
    }
}
