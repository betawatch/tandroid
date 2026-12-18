// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d51 b;

    public /* synthetic */ h(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                new m09(42, d51Var.c, d51Var.X()).show();
                break;
            default:
                if (LaunchActivity.S() != null) {
                    if (d51Var == null) {
                        d51Var = d51.b0(LaunchActivity.S());
                    }
                    if (d51Var != null) {
                        w41 I = d51Var.I(R.raw.msg_antispam, on6.M0(2131745826, null), on6.M0(2131745789, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
