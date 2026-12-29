// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v41 b;

    public /* synthetic */ h(v41 v41Var, byte b) {
        this.a = b;
        this.b = v41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v41 v41Var = this.b;
        switch (b) {
            case 0:
                new dv8(42, v41Var.c, v41Var.X()).show();
                break;
            default:
                if (LaunchActivity.T() != null) {
                    if (v41Var == null) {
                        v41Var = v41.b0(LaunchActivity.T());
                    }
                    if (v41Var != null) {
                        o41 I = v41Var.I(R.raw.msg_antispam, fj6.M0(2131745751, null), fj6.M0(2131745714, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
