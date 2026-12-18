// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class b77 extends dl3 {
    public boolean E0 = false;
    public eq F0;
    public b87 G0;

    public b77() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // dl3, ax4
    public final void I() {
        super.I();
        eq eqVar = this.F0;
        if (eqVar == null || this.E0) {
            return;
        }
        ((a77) eqVar).i(false);
    }

    @Override // dl3
    public final Dialog P() {
        if (this.E0) {
            v77 v77Var = new v77(n());
            this.F0 = v77Var;
            v77Var.i(this.G0);
        } else {
            this.F0 = new a77(n());
        }
        return this.F0;
    }

    @Override // ax4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        eq eqVar = this.F0;
        if (eqVar != null) {
            if (this.E0) {
                ((v77) eqVar).j();
            } else {
                ((a77) eqVar).s();
            }
        }
    }
}
