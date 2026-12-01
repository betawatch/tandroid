// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gyb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oyb b;

    public /* synthetic */ gyb(oyb oybVar, byte b) {
        this.a = b;
        this.b = oybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oyb oybVar = this.b;
        switch (b) {
            case 0:
                oybVar.b(false);
                break;
            case 1:
                oybVar.c();
                break;
            default:
                oybVar.b(false);
                break;
        }
    }
}
