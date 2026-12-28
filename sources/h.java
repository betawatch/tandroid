// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u41 b;

    public /* synthetic */ h(u41 u41Var, byte b) {
        this.a = b;
        this.b = u41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u41 u41Var = this.b;
        switch (b) {
            case 0:
                new lt8(42, u41Var.c, u41Var.X()).show();
                break;
            default:
                if (LaunchActivity.T() != null) {
                    if (u41Var == null) {
                        u41Var = u41.b0(LaunchActivity.T());
                    }
                    if (u41Var != null) {
                        n41 I = u41Var.I(R.raw.msg_antispam, ki6.M0(2131745784, null), ki6.M0(2131745747, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
