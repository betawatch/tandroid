// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class f77 extends zl3 {
    public boolean E0 = false;
    public cr F0;
    public r87 G0;

    public f77() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // zl3
    public final Dialog P() {
        if (this.E0) {
            a87 a87Var = new a87(n());
            this.F0 = a87Var;
            Q();
            a87Var.f(this.G0);
        } else {
            e77 e77Var = new e77(n());
            this.F0 = e77Var;
            Q();
            e77Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        r87 r87Var = this.G0;
        if (r87Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                r87Var = r87.b(bundle.getBundle("selector"));
                this.G0 = r87Var;
            }
            if (r87Var == null) {
                this.G0 = r87.c;
            }
        }
    }

    @Override // xx4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        cr crVar = this.F0;
        if (crVar == null) {
            return;
        }
        if (!this.E0) {
            e77 e77Var = (e77) crVar;
            e77Var.getWindow().setLayout(vzg.a(e77Var.getContext()), -2);
        } else {
            a87 a87Var = (a87) crVar;
            Context context = a87Var.n;
            a87Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : vzg.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
