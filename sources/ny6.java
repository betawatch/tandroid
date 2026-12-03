// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class ny6 extends sh3 {
    public boolean B0 = false;
    public qp C0;
    public a07 D0;

    public ny6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // sh3
    public final Dialog P() {
        if (this.B0) {
            iz6 iz6Var = new iz6(n());
            this.C0 = iz6Var;
            Q();
            iz6Var.f(this.D0);
        } else {
            my6 my6Var = new my6(n());
            this.C0 = my6Var;
            Q();
            my6Var.h(this.D0);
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

    @Override // as4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        qp qpVar = this.C0;
        if (qpVar == null) {
            return;
        }
        if (!this.B0) {
            my6 my6Var = (my6) qpVar;
            my6Var.getWindow().setLayout(h0f.a(my6Var.getContext()), -2);
        } else {
            iz6 iz6Var = (iz6) qpVar;
            Context context = iz6Var.n;
            iz6Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : h0f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
