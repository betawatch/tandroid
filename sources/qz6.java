// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class qz6 extends xh3 {
    public boolean B0 = false;
    public vp C0;
    public r07 D0;

    public qz6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // xh3, ks4
    public final void I() {
        super.I();
        vp vpVar = this.C0;
        if (vpVar == null || this.B0) {
            return;
        }
        ((pz6) vpVar).i(false);
    }

    @Override // xh3
    public final Dialog P() {
        if (this.B0) {
            k07 k07Var = new k07(n());
            this.C0 = k07Var;
            k07Var.i(this.D0);
        } else {
            this.C0 = new pz6(n());
        }
        return this.C0;
    }

    @Override // ks4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        vp vpVar = this.C0;
        if (vpVar != null) {
            if (this.B0) {
                ((k07) vpVar).j();
            } else {
                ((pz6) vpVar).s();
            }
        }
    }
}
