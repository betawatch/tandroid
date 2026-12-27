// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xr3 b;

    public /* synthetic */ nr3(xr3 xr3Var, byte b) {
        this.a = b;
        this.b = xr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xr3 xr3Var = this.b;
        switch (b) {
            case 0:
                dp4 dp4Var = xr3Var.E0;
                if (dp4Var != null) {
                    ((en3) dp4Var).i(false, null, xr3Var.C0, xr3Var.D0);
                    break;
                }
                break;
            default:
                xr3Var.c = ur3.d;
                xr3Var.M.clear();
                int i = xr3Var.J0;
                if (i >= 0 && i < xr3Var.b()) {
                    xr3Var.g(xr3Var.J0);
                }
                xr3Var.P();
                break;
        }
    }
}
