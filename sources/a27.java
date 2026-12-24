// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class a27 extends ni3 {
    public boolean B0 = false;
    public dq C0;
    public m37 D0;

    public a27() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // ni3
    public final Dialog P() {
        if (this.B0) {
            v27 v27Var = new v27(n());
            this.C0 = v27Var;
            Q();
            v27Var.f(this.D0);
        } else {
            z17 z17Var = new z17(n());
            this.C0 = z17Var;
            Q();
            z17Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        m37 m37Var = this.D0;
        if (m37Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                m37Var = m37.b(bundle.getBundle("selector"));
                this.D0 = m37Var;
            }
            if (m37Var == null) {
                this.D0 = m37.c;
            }
        }
    }

    @Override // et4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar == null) {
            return;
        }
        if (!this.B0) {
            z17 z17Var = (z17) dqVar;
            z17Var.getWindow().setLayout(c8f.a(z17Var.getContext()), -2);
        } else {
            v27 v27Var = (v27) dqVar;
            Context context = v27Var.n;
            v27Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : c8f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
