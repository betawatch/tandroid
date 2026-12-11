// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m41 b;

    public /* synthetic */ i(m41 m41Var, byte b) {
        this.a = b;
        this.b = m41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m41 m41Var = this.b;
        switch (b) {
            case 0:
                new os8(42, m41Var.c, m41Var.X()).show();
                break;
            default:
                if (LaunchActivity.S() != null) {
                    if (m41Var == null) {
                        m41Var = m41.b0(LaunchActivity.S());
                    }
                    if (m41Var != null) {
                        e41 I = m41Var.I(R.raw.msg_antispam, jh6.M0(2131745878, null), jh6.M0(2131745841, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
