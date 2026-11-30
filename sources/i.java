// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                new an8(42, e31Var.c, e31Var.X()).show();
                break;
            default:
                if (LaunchActivity.S() != null) {
                    if (e31Var == null) {
                        e31Var = e31.b0(LaunchActivity.S());
                    }
                    if (e31Var != null) {
                        w21 I = e31Var.I(R.raw.msg_antispam, sc6.M0(2131745941, null), sc6.M0(2131745904, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
