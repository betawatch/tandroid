// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ry6 extends nh3 {
    public boolean E0 = false;
    public rq F0;
    public rz6 G0;

    public ry6() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // nh3, mr4
    public final void I() {
        super.I();
        rq rqVar = this.F0;
        if (rqVar == null || this.E0) {
            return;
        }
        ((qy6) rqVar).i(false);
    }

    @Override // nh3
    public final Dialog P() {
        if (this.E0) {
            lz6 lz6Var = new lz6(n());
            this.F0 = lz6Var;
            lz6Var.i(this.G0);
        } else {
            this.F0 = new qy6(n());
        }
        return this.F0;
    }

    @Override // mr4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        rq rqVar = this.F0;
        if (rqVar != null) {
            if (this.E0) {
                ((lz6) rqVar).j();
            } else {
                ((qy6) rqVar).s();
            }
        }
    }
}
