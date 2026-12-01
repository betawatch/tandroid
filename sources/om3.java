// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym3 b;

    public /* synthetic */ om3(ym3 ym3Var, byte b) {
        this.a = b;
        this.b = ym3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym3 ym3Var = this.b;
        switch (b) {
            case 0:
                qi4 qi4Var = ym3Var.B0;
                if (qi4Var != null) {
                    ((di3) qi4Var).i(false, null, ym3Var.z0, ym3Var.A0);
                    break;
                }
                break;
            default:
                ym3Var.c = vm3.d;
                ym3Var.J.clear();
                int i = ym3Var.G0;
                if (i >= 0 && i < ym3Var.b()) {
                    ym3Var.g(ym3Var.G0);
                }
                ym3Var.P();
                break;
        }
    }
}
