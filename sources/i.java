// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e31 b;

    public /* synthetic */ i(e31 e31Var, byte b) {
        this.a = b;
        this.b = e31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e31 e31Var = this.b;
        switch (b) {
            case 0:
                new io8(42, e31Var.c, e31Var.X()).show();
                break;
            default:
                if (LaunchActivity.S() != null) {
                    if (e31Var == null) {
                        e31Var = e31.b0(LaunchActivity.S());
                    }
                    if (e31Var != null) {
                        w21 I = e31Var.I(R.raw.msg_antispam, xd6.M0(2131745941, null), xd6.M0(2131745904, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
