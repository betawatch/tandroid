// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ula b;

    public /* synthetic */ tla(ula ulaVar, byte b) {
        this.a = b;
        this.b = ulaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ula ulaVar = this.b;
        switch (b) {
            case 0:
                if (ulaVar.x) {
                    ulaVar.d();
                    break;
                }
                break;
            default:
                ulaVar.invalidateSelf();
                break;
        }
    }
}
