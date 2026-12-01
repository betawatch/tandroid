// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class abb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cbb b;

    public /* synthetic */ abb(cbb cbbVar, byte b) {
        this.a = b;
        this.b = cbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cbb cbbVar = this.b;
        switch (b) {
            case 0:
                cbbVar.e();
                break;
            default:
                cbbVar.b();
                break;
        }
    }
}
