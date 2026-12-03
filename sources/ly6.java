// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class ly6 extends rh3 {
    public boolean B0 = false;
    public pp C0;
    public zz6 D0;

    public ly6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // rh3
    public final Dialog P() {
        if (this.B0) {
            hz6 hz6Var = new hz6(n());
            this.C0 = hz6Var;
            Q();
            hz6Var.f(this.D0);
        } else {
            ky6 ky6Var = new ky6(n());
            this.C0 = ky6Var;
            Q();
            ky6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        zz6 zz6Var = this.D0;
        if (zz6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                zz6Var = zz6.b(bundle.getBundle("selector"));
                this.D0 = zz6Var;
            }
            if (zz6Var == null) {
                this.D0 = zz6.c;
            }
        }
    }

    @Override // yr4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        pp ppVar = this.C0;
        if (ppVar == null) {
            return;
        }
        if (!this.B0) {
            ky6 ky6Var = (ky6) ppVar;
            ky6Var.getWindow().setLayout(h0f.a(ky6Var.getContext()), -2);
        } else {
            hz6 hz6Var = (hz6) ppVar;
            Context context = hz6Var.n;
            hz6Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : h0f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
