// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class isa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ksa b;

    public /* synthetic */ isa(ksa ksaVar, byte b) {
        this.a = b;
        this.b = ksaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ksa ksaVar = this.b;
        switch (b) {
            case 0:
                ksaVar.W0 = false;
                if (!ksaVar.Z0 && ksaVar.X0) {
                    ksaVar.x(true);
                    break;
                }
                break;
            case 1:
                ksaVar.W0 = false;
                break;
            case 2:
                ksaVar.Z0 = false;
                if (!ksaVar.W0 && ksaVar.X0) {
                    ksaVar.x(true);
                    break;
                }
                break;
            default:
                ksaVar.Z0 = false;
                break;
        }
    }
}
