// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b61 b;

    public /* synthetic */ h(b61 b61Var, byte b) {
        this.a = b;
        this.b = b61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b61 b61Var = this.b;
        switch (b) {
            case 0:
                new a19(42, b61Var.c, b61Var.X()).show();
                break;
            default:
                if (LaunchActivity.T() != null) {
                    if (b61Var == null) {
                        b61Var = b61.b0(LaunchActivity.T());
                    }
                    if (b61Var != null) {
                        u51 I = b61Var.I(R.raw.msg_antispam, uo6.M0(2131745784, null), uo6.M0(2131745747, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
