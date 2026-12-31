// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j41 b;

    public /* synthetic */ h(j41 j41Var, byte b) {
        this.a = b;
        this.b = j41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j41 j41Var = this.b;
        switch (b) {
            case 0:
                new gq8(42, j41Var.c, j41Var.X()).show();
                break;
            default:
                if (LaunchActivity.T() != null) {
                    if (j41Var == null) {
                        j41Var = j41.b0(LaunchActivity.T());
                    }
                    if (j41Var != null) {
                        c41 I = j41Var.I(R.raw.msg_antispam, rf6.M0(2131745751, null), rf6.M0(2131745714, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
