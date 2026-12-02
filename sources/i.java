// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p31 b;

    public /* synthetic */ i(p31 p31Var, byte b) {
        this.a = b;
        this.b = p31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p31 p31Var = this.b;
        switch (b) {
            case 0:
                new op8(42, p31Var.c, p31Var.X()).show();
                break;
            default:
                if (LaunchActivity.S() != null) {
                    if (p31Var == null) {
                        p31Var = p31.b0(LaunchActivity.S());
                    }
                    if (p31Var != null) {
                        h31 I = p31Var.I(R.raw.msg_antispam, ue6.M0(2131745936, null), ue6.M0(2131745899, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
