// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j41 b;

    public /* synthetic */ i(j41 j41Var, byte b) {
        this.a = b;
        this.b = j41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j41 j41Var = this.b;
        switch (b) {
            case 0:
                new lv8(42, j41Var.c, j41Var.X()).show();
                break;
            default:
                if (LaunchActivity.T() != null) {
                    if (j41Var == null) {
                        j41Var = j41.b0(LaunchActivity.T());
                    }
                    if (j41Var != null) {
                        b41 I = j41Var.I(R.raw.msg_antispam, wi6.M0(2131745812, null), wi6.M0(2131745775, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
