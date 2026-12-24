// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class m87 extends hm3 {
    public boolean E0 = false;
    public er F0;
    public n97 G0;

    public m87() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // hm3, ey4
    public final void I() {
        super.I();
        er erVar = this.F0;
        if (erVar == null || this.E0) {
            return;
        }
        ((l87) erVar).i(false);
    }

    @Override // hm3
    public final Dialog P() {
        if (this.E0) {
            g97 g97Var = new g97(n());
            this.F0 = g97Var;
            g97Var.i(this.G0);
        } else {
            this.F0 = new l87(n());
        }
        return this.F0;
    }

    @Override // ey4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        er erVar = this.F0;
        if (erVar != null) {
            if (this.E0) {
                ((g97) erVar).j();
            } else {
                ((l87) erVar).s();
            }
        }
    }
}
