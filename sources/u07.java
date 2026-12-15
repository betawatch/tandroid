// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class u07 extends pi3 {
    public boolean B0 = false;
    public dq C0;
    public g27 D0;

    public u07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // pi3
    public final Dialog P() {
        if (this.B0) {
            p17 p17Var = new p17(n());
            this.C0 = p17Var;
            Q();
            p17Var.f(this.D0);
        } else {
            t07 t07Var = new t07(n());
            this.C0 = t07Var;
            Q();
            t07Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        g27 g27Var = this.D0;
        if (g27Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                g27Var = g27.b(bundle.getBundle("selector"));
                this.D0 = g27Var;
            }
            if (g27Var == null) {
                this.D0 = g27.c;
            }
        }
    }

    @Override // dt4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar == null) {
            return;
        }
        if (!this.B0) {
            t07 t07Var = (t07) dqVar;
            t07Var.getWindow().setLayout(s4f.a(t07Var.getContext()), -2);
        } else {
            p17 p17Var = (p17) dqVar;
            Context context = p17Var.n;
            p17Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : s4f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
