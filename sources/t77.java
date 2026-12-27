// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class t77 extends am3 {
    public boolean E0 = false;
    public cr F0;
    public f97 G0;

    public t77() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // am3
    public final Dialog P() {
        if (this.E0) {
            o87 o87Var = new o87(n());
            this.F0 = o87Var;
            Q();
            o87Var.f(this.G0);
        } else {
            s77 s77Var = new s77(n());
            this.F0 = s77Var;
            Q();
            s77Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        f97 f97Var = this.G0;
        if (f97Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                f97Var = f97.b(bundle.getBundle("selector"));
                this.G0 = f97Var;
            }
            if (f97Var == null) {
                this.G0 = f97.c;
            }
        }
    }

    @Override // yx4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        cr crVar = this.F0;
        if (crVar == null) {
            return;
        }
        if (!this.E0) {
            s77 s77Var = (s77) crVar;
            s77Var.getWindow().setLayout(g1h.a(s77Var.getContext()), -2);
        } else {
            o87 o87Var = (o87) crVar;
            Context context = o87Var.n;
            o87Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : g1h.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
