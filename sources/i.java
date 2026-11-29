// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d41 b;

    public /* synthetic */ i(d41 d41Var, byte b) {
        this.a = b;
        this.b = d41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d41 d41Var = this.b;
        switch (b) {
            case 0:
                new jn8(42, d41Var.c, d41Var.X()).show();
                break;
            default:
                if (LaunchActivity.S() != null) {
                    if (d41Var == null) {
                        d41Var = d41.b0(LaunchActivity.S());
                    }
                    if (d41Var != null) {
                        v31 I = d41Var.I(R.raw.msg_antispam, nd6.M0(2131745917, null), nd6.M0(2131745880, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
