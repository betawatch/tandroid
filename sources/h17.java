// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class h17 extends cj3 {
    public boolean E0 = false;
    public pq F0;
    public i27 G0;

    public h17() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // cj3, zt4
    public final void I() {
        super.I();
        pq pqVar = this.F0;
        if (pqVar == null || this.E0) {
            return;
        }
        ((g17) pqVar).i(false);
    }

    @Override // cj3
    public final Dialog P() {
        if (this.E0) {
            b27 b27Var = new b27(n());
            this.F0 = b27Var;
            b27Var.i(this.G0);
        } else {
            this.F0 = new g17(n());
        }
        return this.F0;
    }

    @Override // zt4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        pq pqVar = this.F0;
        if (pqVar != null) {
            if (this.E0) {
                ((b27) pqVar).j();
            } else {
                ((g17) pqVar).s();
            }
        }
    }
}
