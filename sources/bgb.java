// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dgb b;

    public /* synthetic */ bgb(dgb dgbVar, byte b) {
        this.a = b;
        this.b = dgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dgb dgbVar = this.b;
        switch (b) {
            case 0:
                dgbVar.e();
                break;
            default:
                dgbVar.b();
                break;
        }
    }
}
