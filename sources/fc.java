// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
