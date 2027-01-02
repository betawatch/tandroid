// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d41 b;

    public /* synthetic */ h(d41 d41Var, byte b) {
        this.a = b;
        this.b = d41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d41 d41Var = this.b;
        switch (b) {
            case 0:
                new gn8(42, d41Var.c, d41Var.X()).show();
                break;
            default:
                if (LaunchActivity.T() != null) {
                    if (d41Var == null) {
                        d41Var = d41.b0(LaunchActivity.T());
                    }
                    if (d41Var != null) {
                        w31 I = d41Var.I(R.raw.msg_antispam, md6.M0(2131745751, null), md6.M0(2131745714, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
