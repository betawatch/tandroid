// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class a87 extends hm3 {
    public boolean E0 = false;
    public er F0;
    public n97 G0;

    public a87() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // hm3
    public final Dialog P() {
        if (this.E0) {
            v87 v87Var = new v87(n());
            this.F0 = v87Var;
            Q();
            v87Var.f(this.G0);
        } else {
            z77 z77Var = new z77(n());
            this.F0 = z77Var;
            Q();
            z77Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        n97 n97Var = this.G0;
        if (n97Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                n97Var = n97.b(bundle.getBundle("selector"));
                this.G0 = n97Var;
            }
            if (n97Var == null) {
                this.G0 = n97.c;
            }
        }
    }

    @Override // ey4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        er erVar = this.F0;
        if (erVar == null) {
            return;
        }
        if (!this.E0) {
            z77 z77Var = (z77) erVar;
            z77Var.getWindow().setLayout(zhf.a(z77Var.getContext()), -2);
        } else {
            v87 v87Var = (v87) erVar;
            Context context = v87Var.n;
            v87Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : zhf.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
