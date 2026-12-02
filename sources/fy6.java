// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class fy6 extends yg3 {
    public boolean B0 = false;
    public cp C0;
    public gz6 D0;

    public fy6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // yg3, fr4
    public final void I() {
        super.I();
        cp cpVar = this.C0;
        if (cpVar == null || this.B0) {
            return;
        }
        ((ey6) cpVar).i(false);
    }

    @Override // yg3
    public final Dialog P() {
        if (this.B0) {
            zy6 zy6Var = new zy6(n());
            this.C0 = zy6Var;
            zy6Var.i(this.D0);
        } else {
            this.C0 = new ey6(n());
        }
        return this.C0;
    }

    @Override // fr4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        cp cpVar = this.C0;
        if (cpVar != null) {
            if (this.B0) {
                ((zy6) cpVar).j();
            } else {
                ((ey6) cpVar).s();
            }
        }
    }
}
