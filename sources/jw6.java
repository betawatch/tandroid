// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class jw6 extends kg3 {
    public boolean E0 = false;
    public rq F0;
    public kx6 G0;

    public jw6() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // kg3, sp4
    public final void I() {
        super.I();
        rq rqVar = this.F0;
        if (rqVar == null || this.E0) {
            return;
        }
        ((iw6) rqVar).i(false);
    }

    @Override // kg3
    public final Dialog P() {
        if (this.E0) {
            dx6 dx6Var = new dx6(n());
            this.F0 = dx6Var;
            dx6Var.i(this.G0);
        } else {
            this.F0 = new iw6(n());
        }
        return this.F0;
    }

    @Override // sp4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        rq rqVar = this.F0;
        if (rqVar != null) {
            if (this.E0) {
                ((dx6) rqVar).j();
            } else {
                ((iw6) rqVar).s();
            }
        }
    }
}
