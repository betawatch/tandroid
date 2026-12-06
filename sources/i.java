// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h41 b;

    public /* synthetic */ i(h41 h41Var, byte b) {
        this.a = b;
        this.b = h41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h41 h41Var = this.b;
        switch (b) {
            case 0:
                new tr8(42, h41Var.c, h41Var.X()).show();
                break;
            default:
                if (LaunchActivity.S() != null) {
                    if (h41Var == null) {
                        h41Var = h41.b0(LaunchActivity.S());
                    }
                    if (h41Var != null) {
                        z31 I = h41Var.I(R.raw.msg_antispam, fg6.M0(2131745895, null), fg6.M0(2131745858, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
