// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class exc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ixc b;

    public /* synthetic */ exc(ixc ixcVar, byte b) {
        this.a = b;
        this.b = ixcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ixc ixcVar = this.b;
        switch (b) {
            case 0:
                ixcVar.i();
                break;
            default:
                Runnable runnable = ixcVar.d0;
                ixcVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
