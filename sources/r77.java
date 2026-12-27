// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class r77 extends zl3 {
    public boolean E0 = false;
    public cr F0;
    public r87 G0;

    public r77() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // zl3, xx4
    public final void I() {
        super.I();
        cr crVar = this.F0;
        if (crVar == null || this.E0) {
            return;
        }
        ((q77) crVar).i(false);
    }

    @Override // zl3
    public final Dialog P() {
        if (this.E0) {
            l87 l87Var = new l87(n());
            this.F0 = l87Var;
            l87Var.i(this.G0);
        } else {
            this.F0 = new q77(n());
        }
        return this.F0;
    }

    @Override // xx4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        cr crVar = this.F0;
        if (crVar != null) {
            if (this.E0) {
                ((l87) crVar).j();
            } else {
                ((q77) crVar).s();
            }
        }
    }
}
