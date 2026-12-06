// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class dz6 extends xh3 {
    public boolean B0 = false;
    public vp C0;
    public r07 D0;

    public dz6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // xh3
    public final Dialog P() {
        if (this.B0) {
            zz6 zz6Var = new zz6(n());
            this.C0 = zz6Var;
            Q();
            zz6Var.f(this.D0);
        } else {
            cz6 cz6Var = new cz6(n());
            this.C0 = cz6Var;
            Q();
            cz6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        r07 r07Var = this.D0;
        if (r07Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                r07Var = r07.b(bundle.getBundle("selector"));
                this.D0 = r07Var;
            }
            if (r07Var == null) {
                this.D0 = r07.c;
            }
        }
    }

    @Override // ks4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        vp vpVar = this.C0;
        if (vpVar == null) {
            return;
        }
        if (!this.B0) {
            cz6 cz6Var = (cz6) vpVar;
            cz6Var.getWindow().setLayout(c2f.a(cz6Var.getContext()), -2);
        } else {
            zz6 zz6Var = (zz6) vpVar;
            Context context = zz6Var.n;
            zz6Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : c2f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
