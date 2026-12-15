// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zlb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ kkb(zlb zlbVar, boolean z, byte b) {
        this.a = b;
        this.b = zlbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                zlbVar.S = null;
                zlbVar.e = false;
                zlbVar.p(z);
                break;
            case 1:
                zlbVar.d(z);
                break;
            default:
                if (!z) {
                    zlbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
