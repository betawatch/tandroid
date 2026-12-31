// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class gy6 extends nh3 {
    public boolean E0 = false;
    public rq F0;
    public rz6 G0;

    public gy6() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // nh3
    public final Dialog P() {
        if (this.E0) {
            az6 az6Var = new az6(n());
            this.F0 = az6Var;
            Q();
            az6Var.f(this.G0);
        } else {
            fy6 fy6Var = new fy6(n());
            this.F0 = fy6Var;
            Q();
            fy6Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        rz6 rz6Var = this.G0;
        if (rz6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                rz6Var = rz6.b(bundle.getBundle("selector"));
                this.G0 = rz6Var;
            }
            if (rz6Var == null) {
                this.G0 = rz6.c;
            }
        }
    }

    @Override // mr4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        rq rqVar = this.F0;
        if (rqVar == null) {
            return;
        }
        if (!this.E0) {
            fy6 fy6Var = (fy6) rqVar;
            fy6Var.getWindow().setLayout(u3i.a(fy6Var.getContext()), -2);
        } else {
            az6 az6Var = (az6) rqVar;
            Context context = az6Var.n;
            az6Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : u3i.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
