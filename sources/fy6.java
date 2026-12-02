// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
