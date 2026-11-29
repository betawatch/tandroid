// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class nw6 extends ch3 {
    public boolean B0 = false;
    public dq C0;
    public ay6 D0;

    public nw6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // ch3
    public final Dialog P() {
        if (this.B0) {
            jx6 jx6Var = new jx6(n());
            this.C0 = jx6Var;
            Q();
            jx6Var.f(this.D0);
        } else {
            mw6 mw6Var = new mw6(n());
            this.C0 = mw6Var;
            Q();
            mw6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        ay6 ay6Var = this.D0;
        if (ay6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                ay6Var = ay6.b(bundle.getBundle("selector"));
                this.D0 = ay6Var;
            }
            if (ay6Var == null) {
                this.D0 = ay6.c;
            }
        }
    }

    @Override // jq4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar == null) {
            return;
        }
        if (!this.B0) {
            mw6 mw6Var = (mw6) dqVar;
            mw6Var.getWindow().setLayout(wwe.a(mw6Var.getContext()), -2);
        } else {
            jx6 jx6Var = (jx6) dqVar;
            Context context = jx6Var.n;
            jx6Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : wwe.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
