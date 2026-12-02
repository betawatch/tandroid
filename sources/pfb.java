// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
