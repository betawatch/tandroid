// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
