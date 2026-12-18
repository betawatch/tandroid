// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class p67 extends dl3 {
    public boolean E0 = false;
    public eq F0;
    public b87 G0;

    public p67() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // dl3
    public final Dialog P() {
        if (this.E0) {
            k77 k77Var = new k77(n());
            this.F0 = k77Var;
            Q();
            k77Var.f(this.G0);
        } else {
            o67 o67Var = new o67(n());
            this.F0 = o67Var;
            Q();
            o67Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        b87 b87Var = this.G0;
        if (b87Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                b87Var = b87.b(bundle.getBundle("selector"));
                this.G0 = b87Var;
            }
            if (b87Var == null) {
                this.G0 = b87.c;
            }
        }
    }

    @Override // ax4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        eq eqVar = this.F0;
        if (eqVar == null) {
            return;
        }
        if (!this.E0) {
            o67 o67Var = (o67) eqVar;
            o67Var.getWindow().setLayout(mff.a(o67Var.getContext()), -2);
        } else {
            k77 k77Var = (k77) eqVar;
            Context context = k77Var.n;
            k77Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : mff.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
