// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b41 b;

    public /* synthetic */ i(b41 b41Var, byte b) {
        this.a = b;
        this.b = b41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b41 b41Var = this.b;
        switch (b) {
            case 0:
                new dq8(42, b41Var.c, b41Var.X()).show();
                break;
            default:
                if (LaunchActivity.S() != null) {
                    if (b41Var == null) {
                        b41Var = b41.b0(LaunchActivity.S());
                    }
                    if (b41Var != null) {
                        t31 I = b41Var.I(R.raw.msg_antispam, pf6.M0(2131745936, null), pf6.M0(2131745899, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
