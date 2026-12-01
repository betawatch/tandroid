// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;
    public final /* synthetic */ wy4 c;

    public /* synthetic */ uwa(wza wzaVar, wy4 wy4Var, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = wy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wy4 wy4Var = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                if (wy4Var != null) {
                    wy4Var.dismiss();
                    wzaVar.M0 = true;
                }
                wzaVar.dismiss();
                break;
            default:
                if (wy4Var != null) {
                    wy4Var.dismiss();
                    wzaVar.M0 = true;
                }
                wzaVar.dismiss();
                break;
        }
    }
}
