// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class uw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax3 b;

    public /* synthetic */ uw3(ax3 ax3Var, byte b) {
        this.a = b;
        this.b = ax3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ax3 ax3Var = this.b;
        switch (b) {
            case 0:
                ax3Var.b();
                break;
            case 1:
                ax3Var.e = false;
                xw3 xw3Var = ax3Var.s;
                if (xw3Var != null) {
                    xw3Var.a(true);
                    ax3Var.s = null;
                }
                zw3 zw3Var = ax3Var.n;
                if (zw3Var != null) {
                    zw3Var.a();
                }
                ax3Var.c = false;
                ax3Var.d();
                break;
            default:
                if (ax3Var.c && ax3Var.r != null) {
                    ax3Var.n.b(R.raw.error, 3500, uo6.N0("VideoConvertFail"));
                    ax3Var.c = false;
                    ax3Var.d();
                    break;
                }
                break;
        }
    }
}
