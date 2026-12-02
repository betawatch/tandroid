// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc b;

    public /* synthetic */ fc(gc gcVar, byte b) {
        this.a = b;
        this.b = gcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gc gcVar = this.b;
        switch (b) {
            case 0:
                gcVar.invalidateSelf();
                break;
            case 1:
            default:
                gcVar.a();
                break;
        }
    }
}
