// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sn8 b;

    public /* synthetic */ kn8(sn8 sn8Var, boolean z) {
        this.a = (byte) 0;
        this.b = sn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sn8 sn8Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new kn8(sn8Var, (byte) 3));
                hc2 hc2Var = sn8Var.P;
                if (hc2Var != null) {
                    hc2Var.setVisibility(0);
                    hc2 hc2Var2 = sn8Var.P;
                    hc2Var2.j6 = null;
                    hc2Var2.invalidate();
                }
                xt1 xt1Var = sn8Var.i0;
                if (xt1Var != null) {
                    pm.h3(xt1Var);
                    sn8Var.i0 = null;
                    break;
                }
                break;
            case 1:
                sn8Var.b(false);
                break;
            case 2:
                sn8Var.b(false);
                break;
            default:
                sn8Var.c();
                break;
        }
    }

    public /* synthetic */ kn8(sn8 sn8Var, byte b) {
        this.a = b;
        this.b = sn8Var;
    }
}
