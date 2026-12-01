// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class tx6 extends yg3 {
    public boolean B0 = false;
    public cp C0;
    public gz6 D0;

    public tx6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // yg3
    public final Dialog P() {
        if (this.B0) {
            oy6 oy6Var = new oy6(n());
            this.C0 = oy6Var;
            Q();
            oy6Var.f(this.D0);
        } else {
            sx6 sx6Var = new sx6(n());
            this.C0 = sx6Var;
            Q();
            sx6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        gz6 gz6Var = this.D0;
        if (gz6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                gz6Var = gz6.b(bundle.getBundle("selector"));
                this.D0 = gz6Var;
            }
            if (gz6Var == null) {
                this.D0 = gz6.c;
            }
        }
    }

    @Override // fr4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        cp cpVar = this.C0;
        if (cpVar == null) {
            return;
        }
        if (!this.B0) {
            sx6 sx6Var = (sx6) cpVar;
            sx6Var.getWindow().setLayout(kze.a(sx6Var.getContext()), -2);
        } else {
            oy6 oy6Var = (oy6) cpVar;
            Context context = oy6Var.n;
            oy6Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : kze.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
