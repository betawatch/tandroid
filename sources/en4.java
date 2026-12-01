// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ btb b;

    public /* synthetic */ en4(btb btbVar, byte b) {
        this.a = b;
        this.b = btbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        btb btbVar = this.b;
        switch (b) {
            case 0:
                nr7.e().k(nr7.w4, btbVar, Boolean.TRUE, null, -1);
                break;
            default:
                btbVar.r();
                break;
        }
    }
}
