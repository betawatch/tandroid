// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class okb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;

    public /* synthetic */ okb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.j0(false);
                ulbVar.f2 = null;
                break;
            default:
                ulbVar.T();
                break;
        }
    }
}
