// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ix6 extends fg3 {
    public boolean B0 = false;
    public dp C0;
    public iy6 D0;

    public ix6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // fg3, jq4
    public final void I() {
        super.I();
        dp dpVar = this.C0;
        if (dpVar == null || this.B0) {
            return;
        }
        ((hx6) dpVar).i(false);
    }

    @Override // fg3
    public final Dialog P() {
        if (this.B0) {
            cy6 cy6Var = new cy6(n());
            this.C0 = cy6Var;
            cy6Var.i(this.D0);
        } else {
            this.C0 = new hx6(n());
        }
        return this.C0;
    }

    @Override // jq4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dp dpVar = this.C0;
        if (dpVar != null) {
            if (this.B0) {
                ((cy6) dpVar).j();
            } else {
                ((hx6) dpVar).s();
            }
        }
    }
}
