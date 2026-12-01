// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vgb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ hfb(vgb vgbVar, boolean z, byte b) {
        this.a = b;
        this.b = vgbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                vgbVar.S = null;
                vgbVar.e = false;
                vgbVar.p(z);
                break;
            case 1:
                vgbVar.d(z);
                break;
            default:
                if (!z) {
                    vgbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
