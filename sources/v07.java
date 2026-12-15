// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class v07 extends pi3 {
    public boolean B0 = false;
    public dq C0;
    public h27 D0;

    public v07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // pi3
    public final Dialog P() {
        if (this.B0) {
            q17 q17Var = new q17(n());
            this.C0 = q17Var;
            Q();
            q17Var.f(this.D0);
        } else {
            u07 u07Var = new u07(n());
            this.C0 = u07Var;
            Q();
            u07Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        h27 h27Var = this.D0;
        if (h27Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                h27Var = h27.b(bundle.getBundle("selector"));
                this.D0 = h27Var;
            }
            if (h27Var == null) {
                this.D0 = h27.c;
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
            u07 u07Var = (u07) dqVar;
            u07Var.getWindow().setLayout(u4f.a(u07Var.getContext()), -2);
        } else {
            q17 q17Var = (q17) dqVar;
            Context context = q17Var.n;
            q17Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : u4f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
