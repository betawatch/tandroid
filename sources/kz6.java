// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class kz6 extends rh3 {
    public boolean B0 = false;
    public qp C0;
    public l07 D0;

    public kz6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // rh3, is4
    public final void I() {
        super.I();
        qp qpVar = this.C0;
        if (qpVar == null || this.B0) {
            return;
        }
        ((jz6) qpVar).i(false);
    }

    @Override // rh3
    public final Dialog P() {
        if (this.B0) {
            e07 e07Var = new e07(n());
            this.C0 = e07Var;
            e07Var.i(this.D0);
        } else {
            this.C0 = new jz6(n());
        }
        return this.C0;
    }

    @Override // is4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        qp qpVar = this.C0;
        if (qpVar != null) {
            if (this.B0) {
                ((e07) qpVar).j();
            } else {
                ((jz6) qpVar).s();
            }
        }
    }
}
