// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vgb b;

    public /* synthetic */ pfb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                vgbVar.j0(false);
                vgbVar.f2 = null;
                break;
            case 1:
                vgbVar.j0(false);
                vgbVar.f2 = null;
                break;
            default:
                vgbVar.T();
                break;
        }
    }
}
