// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class jk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk9 b;

    public /* synthetic */ jk9(zk9 zk9Var, byte b) {
        this.a = b;
        this.b = zk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zk9 zk9Var = this.b;
        switch (b) {
            case 0:
                zk9Var.O0();
                break;
            case 1:
                if (zk9Var.O0 != 0) {
                    zk9Var.e0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (zk9Var.O0 != 1) {
                    zk9Var.l0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (zk9Var.O0 != 2) {
                    zk9Var.z0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                zk9Var.u0();
                break;
            case 5:
                zk9Var.D0(2147483646, 0, true);
                w97 w97Var = zk9Var.S0;
                if (w97Var != null) {
                    w97Var.f(false);
                    zk9Var.S0 = null;
                    break;
                }
                break;
            default:
                zk9Var.D0(0, 0, false);
                w97 w97Var2 = zk9Var.S0;
                if (w97Var2 != null) {
                    w97Var2.f(true);
                    zk9Var.S0 = null;
                    break;
                }
                break;
        }
    }
}
