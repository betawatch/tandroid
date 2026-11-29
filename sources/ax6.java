// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ax6 extends ch3 {
    public boolean B0 = false;
    public dq C0;
    public ay6 D0;

    public ax6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // ch3, jq4
    public final void I() {
        super.I();
        dq dqVar = this.C0;
        if (dqVar == null || this.B0) {
            return;
        }
        ((zw6) dqVar).i(false);
    }

    @Override // ch3
    public final Dialog P() {
        if (this.B0) {
            ux6 ux6Var = new ux6(n());
            this.C0 = ux6Var;
            ux6Var.i(this.D0);
        } else {
            this.C0 = new zw6(n());
        }
        return this.C0;
    }

    @Override // jq4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar != null) {
            if (this.B0) {
                ((ux6) dqVar).j();
            } else {
                ((zw6) dqVar).s();
            }
        }
    }
}
