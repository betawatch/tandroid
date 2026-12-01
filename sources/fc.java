// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
