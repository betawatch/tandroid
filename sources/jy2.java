// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yy2 b;

    public /* synthetic */ jy2(yy2 yy2Var, byte b) {
        this.a = b;
        this.b = yy2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yy2 yy2Var = this.b;
        switch (b) {
            case 0:
                yy2Var.c0 = null;
                break;
            case 1:
                yy2Var.A.g0(null);
                l58 l58Var = yy2Var.C;
                if (l58Var != null) {
                    l58Var.a();
                    yy2Var.z.removeView(yy2Var.C);
                    yy2Var.C = null;
                    break;
                }
                break;
            default:
                yy2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(t63.h).start();
                break;
        }
    }
}
