// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w3c b;

    public /* synthetic */ p3c(w3c w3cVar, byte b) {
        this.a = b;
        this.b = w3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w3c w3cVar = this.b;
        switch (b) {
            case 0:
                w3cVar.b(false);
                break;
            case 1:
                w3cVar.c();
                break;
            default:
                w3cVar.b(false);
                break;
        }
    }
}
