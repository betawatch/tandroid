// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1d b;

    public /* synthetic */ c1d(d1d d1dVar, byte b) {
        this.a = b;
        this.b = d1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d1d d1dVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new c1d(d1dVar, (byte) 1));
                break;
            default:
                d1dVar.a();
                break;
        }
    }
}
