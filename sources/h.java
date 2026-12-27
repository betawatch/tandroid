// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x51 b;

    public /* synthetic */ h(x51 x51Var, byte b) {
        this.a = b;
        this.b = x51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x51 x51Var = this.b;
        switch (b) {
            case 0:
                new w19(42, x51Var.c, x51Var.X()).show();
                break;
            default:
                if (LaunchActivity.T() != null) {
                    if (x51Var == null) {
                        x51Var = x51.b0(LaunchActivity.T());
                    }
                    if (x51Var != null) {
                        q51 I = x51Var.I(R.raw.msg_antispam, qo6.M0(2131745784, null), qo6.M0(2131745747, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
