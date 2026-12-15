// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ fkb(ulb ulbVar, boolean z, byte b) {
        this.a = b;
        this.b = ulbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.S = null;
                ulbVar.e = false;
                ulbVar.p(z);
                break;
            case 1:
                ulbVar.d(z);
                break;
            default:
                if (!z) {
                    ulbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
