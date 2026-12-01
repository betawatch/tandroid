// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ja8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yeb b;

    public /* synthetic */ ja8(yeb yebVar, byte b) {
        this.a = b;
        this.b = yebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yeb yebVar = this.b;
        switch (b) {
            case 0:
                yebVar.dismiss();
                break;
            case 1:
                yebVar.dismiss();
                break;
            default:
                yebVar.onBackPressed();
                break;
        }
    }
}
