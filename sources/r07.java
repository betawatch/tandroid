// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class r07 extends oi3 {
    public boolean B0 = false;
    public dq C0;
    public d27 D0;

    public r07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // oi3
    public final Dialog P() {
        if (this.B0) {
            m17 m17Var = new m17(n());
            this.C0 = m17Var;
            Q();
            m17Var.f(this.D0);
        } else {
            q07 q07Var = new q07(n());
            this.C0 = q07Var;
            Q();
            q07Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        d27 d27Var = this.D0;
        if (d27Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                d27Var = d27.b(bundle.getBundle("selector"));
                this.D0 = d27Var;
            }
            if (d27Var == null) {
                this.D0 = d27.c;
            }
        }
    }

    @Override // bt4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar == null) {
            return;
        }
        if (!this.B0) {
            q07 q07Var = (q07) dqVar;
            q07Var.getWindow().setLayout(i4f.a(q07Var.getContext()), -2);
        } else {
            m17 m17Var = (m17) dqVar;
            Context context = m17Var.n;
            m17Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : i4f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
