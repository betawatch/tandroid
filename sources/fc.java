// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
