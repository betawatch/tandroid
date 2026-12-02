// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class my6 extends rh3 {
    public boolean B0 = false;
    public pp C0;
    public a07 D0;

    public my6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // rh3
    public final Dialog P() {
        if (this.B0) {
            iz6 iz6Var = new iz6(n());
            this.C0 = iz6Var;
            Q();
            iz6Var.f(this.D0);
        } else {
            ly6 ly6Var = new ly6(n());
            this.C0 = ly6Var;
            Q();
            ly6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        a07 a07Var = this.D0;
        if (a07Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                a07Var = a07.b(bundle.getBundle("selector"));
                this.D0 = a07Var;
            }
            if (a07Var == null) {
                this.D0 = a07.c;
            }
        }
    }

    @Override // zr4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        pp ppVar = this.C0;
        if (ppVar == null) {
            return;
        }
        if (!this.B0) {
            ly6 ly6Var = (ly6) ppVar;
            ly6Var.getWindow().setLayout(i0f.a(ly6Var.getContext()), -2);
        } else {
            iz6 iz6Var = (iz6) ppVar;
            Context context = iz6Var.n;
            iz6Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : i0f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
