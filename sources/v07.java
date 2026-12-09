// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class v07 extends di3 {
    public boolean B0 = false;
    public cq C0;
    public v17 D0;

    public v07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // di3, qs4
    public final void I() {
        super.I();
        cq cqVar = this.C0;
        if (cqVar == null || this.B0) {
            return;
        }
        ((u07) cqVar).i(false);
    }

    @Override // di3
    public final Dialog P() {
        if (this.B0) {
            p17 p17Var = new p17(n());
            this.C0 = p17Var;
            p17Var.i(this.D0);
        } else {
            this.C0 = new u07(n());
        }
        return this.C0;
    }

    @Override // qs4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        cq cqVar = this.C0;
        if (cqVar != null) {
            if (this.B0) {
                ((p17) cqVar).j();
            } else {
                ((u07) cqVar).s();
            }
        }
    }
}
