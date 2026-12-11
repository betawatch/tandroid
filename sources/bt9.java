// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class bt9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new bt9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        TL_iv.RichText richText;
        ct9 ct9Var = (ct9) view;
        wl0 wl0Var = (wl0) ggcVar.H;
        at9 at9Var = (at9) ggcVar.I;
        pn9 pn9Var = ct9Var.r;
        ct9Var.a = wl0Var;
        ct9Var.s = at9Var;
        ct9Var.f(am.M(16.0f), am.M(1.0f), am.M(16.0f), am.M(8.0f));
        ct9Var.c(wl0Var);
        if (at9Var != null) {
            richText = (TL_iv.RichText) ((ip9) at9Var).a.v3.get(Long.valueOf(wl0Var.t));
        } else {
            richText = null;
        }
        if (String.valueOf(pn9Var.getText()).equals(zt9.l(richText))) {
            return;
        }
        pn9Var.setTextSilently(ay3.m(zt9.r(richText, null, true), pn9Var.getPaint().getFontMetricsInt(), false, null, 0));
        pn9Var.f();
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new ct9(context, ewbVar);
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
