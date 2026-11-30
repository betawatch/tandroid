// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax2 b;

    public /* synthetic */ lw2(ax2 ax2Var, byte b) {
        this.a = b;
        this.b = ax2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ax2 ax2Var = this.b;
        switch (b) {
            case 0:
                ax2Var.c0 = null;
                break;
            case 1:
                ax2Var.A.g0(null);
                nz7 nz7Var = ax2Var.C;
                if (nz7Var != null) {
                    nz7Var.a();
                    ax2Var.z.removeView(ax2Var.C);
                    ax2Var.C = null;
                    break;
                }
                break;
            default:
                ax2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(t43.h).start();
                break;
        }
    }
}
