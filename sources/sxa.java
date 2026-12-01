// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;

    public /* synthetic */ sxa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.V1();
                break;
            case 1:
                wzaVar.onBackPressed();
                break;
            default:
                new xg5(wzaVar.getContext()).show();
                break;
        }
    }
}
