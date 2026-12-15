// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class h17 extends pi3 {
    public boolean B0 = false;
    public dq C0;
    public h27 D0;

    public h17() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // pi3, et4
    public final void I() {
        super.I();
        dq dqVar = this.C0;
        if (dqVar == null || this.B0) {
            return;
        }
        ((g17) dqVar).i(false);
    }

    @Override // pi3
    public final Dialog P() {
        if (this.B0) {
            b27 b27Var = new b27(n());
            this.C0 = b27Var;
            b27Var.i(this.D0);
        } else {
            this.C0 = new g17(n());
        }
        return this.C0;
    }

    @Override // et4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar != null) {
            if (this.B0) {
                ((b27) dqVar).j();
            } else {
                ((g17) dqVar).s();
            }
        }
    }
}
