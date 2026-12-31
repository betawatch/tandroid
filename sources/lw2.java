// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw2 b;

    public /* synthetic */ lw2(zw2 zw2Var, byte b) {
        this.a = b;
        this.b = zw2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zw2 zw2Var = this.b;
        switch (b) {
            case 0:
                zw2Var.c0 = null;
                break;
            case 1:
                zw2Var.A.e0(null);
                t38 t38Var = zw2Var.C;
                if (t38Var != null) {
                    t38Var.a();
                    zw2Var.z.removeView(zw2Var.C);
                    zw2Var.C = null;
                    break;
                }
                break;
            default:
                zw2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(t43.h).start();
                break;
        }
    }
}
