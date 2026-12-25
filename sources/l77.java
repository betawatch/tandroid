// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class l77 extends fm3 {
    public boolean E0 = false;
    public er F0;
    public y87 G0;

    public l77() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // fm3
    public final Dialog P() {
        if (this.E0) {
            g87 g87Var = new g87(n());
            this.F0 = g87Var;
            Q();
            g87Var.f(this.G0);
        } else {
            k77 k77Var = new k77(n());
            this.F0 = k77Var;
            Q();
            k77Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        y87 y87Var = this.G0;
        if (y87Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                y87Var = y87.b(bundle.getBundle("selector"));
                this.G0 = y87Var;
            }
            if (y87Var == null) {
                this.G0 = y87.c;
            }
        }
    }

    @Override // cy4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        er erVar = this.F0;
        if (erVar == null) {
            return;
        }
        if (!this.E0) {
            k77 k77Var = (k77) erVar;
            k77Var.getWindow().setLayout(rgf.a(k77Var.getContext()), -2);
        } else {
            g87 g87Var = (g87) erVar;
            Context context = g87Var.n;
            g87Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : rgf.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
