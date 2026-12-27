// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w51 b;

    public /* synthetic */ h(w51 w51Var, byte b) {
        this.a = b;
        this.b = w51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w51 w51Var = this.b;
        switch (b) {
            case 0:
                new w09(42, w51Var.c, w51Var.X()).show();
                break;
            default:
                if (LaunchActivity.T() != null) {
                    if (w51Var == null) {
                        w51Var = w51.b0(LaunchActivity.T());
                    }
                    if (w51Var != null) {
                        p51 I = w51Var.I(R.raw.msg_antispam, oo6.M0(2131745784, null), oo6.M0(2131745747, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
