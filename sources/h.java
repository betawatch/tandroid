// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d61 b;

    public /* synthetic */ h(d61 d61Var, byte b) {
        this.a = b;
        this.b = d61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d61 d61Var = this.b;
        switch (b) {
            case 0:
                new z19(42, d61Var.c, d61Var.X()).show();
                break;
            default:
                if (LaunchActivity.T() != null) {
                    if (d61Var == null) {
                        d61Var = d61.b0(LaunchActivity.T());
                    }
                    if (d61Var != null) {
                        w51 I = d61Var.I(R.raw.msg_antispam, xo6.M0(2131745781, null), xo6.M0(2131745744, null));
                        I.j = 5000;
                        I.j();
                        break;
                    }
                }
                break;
        }
    }
}
