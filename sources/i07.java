// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class i07 extends di3 {
    public boolean B0 = false;
    public cq C0;
    public v17 D0;

    public i07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // di3
    public final Dialog P() {
        if (this.B0) {
            e17 e17Var = new e17(n());
            this.C0 = e17Var;
            Q();
            e17Var.f(this.D0);
        } else {
            h07 h07Var = new h07(n());
            this.C0 = h07Var;
            Q();
            h07Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        v17 v17Var = this.D0;
        if (v17Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                v17Var = v17.b(bundle.getBundle("selector"));
                this.D0 = v17Var;
            }
            if (v17Var == null) {
                this.D0 = v17.c;
            }
        }
    }

    @Override // qs4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        cq cqVar = this.C0;
        if (cqVar == null) {
            return;
        }
        if (!this.B0) {
            h07 h07Var = (h07) cqVar;
            h07Var.getWindow().setLayout(x2f.a(h07Var.getContext()), -2);
        } else {
            e17 e17Var = (e17) cqVar;
            Context context = e17Var.n;
            e17Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : x2f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
