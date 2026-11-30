// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class tv6 extends cg3 {
    public boolean B0 = false;
    public dp C0;
    public hx6 D0;

    public tv6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // cg3
    public final Dialog P() {
        if (this.B0) {
            pw6 pw6Var = new pw6(n());
            this.C0 = pw6Var;
            Q();
            pw6Var.f(this.D0);
        } else {
            sv6 sv6Var = new sv6(n());
            this.C0 = sv6Var;
            Q();
            sv6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        hx6 hx6Var = this.D0;
        if (hx6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                hx6Var = hx6.b(bundle.getBundle("selector"));
                this.D0 = hx6Var;
            }
            if (hx6Var == null) {
                this.D0 = hx6.c;
            }
        }
    }

    @Override // eq4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dp dpVar = this.C0;
        if (dpVar == null) {
            return;
        }
        if (!this.B0) {
            sv6 sv6Var = (sv6) dpVar;
            sv6Var.getWindow().setLayout(jwe.a(sv6Var.getContext()), -2);
        } else {
            pw6 pw6Var = (pw6) dpVar;
            Context context = pw6Var.n;
            pw6Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : jwe.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
