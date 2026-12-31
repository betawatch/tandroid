// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ps1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs1 b;

    public /* synthetic */ ps1(qs1 qs1Var, byte b) {
        this.a = b;
        this.b = qs1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qs1 qs1Var = this.b;
        switch (b) {
            case 0:
                xr1 xr1Var = qs1Var.L.e0;
                if (xr1Var != null) {
                    xr1Var.X0 = false;
                    ny1 ny1Var = xr1Var.Y0;
                    if (ny1Var != null) {
                        ny1Var.s(false);
                        break;
                    }
                }
                break;
            default:
                xr1 xr1Var2 = qs1Var.L.e0;
                if (xr1Var2 != null) {
                    xr1Var2.v1();
                    break;
                }
                break;
        }
    }
}
