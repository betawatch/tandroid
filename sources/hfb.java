// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
