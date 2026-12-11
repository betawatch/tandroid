// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class cn9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new cn9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        dn9 dn9Var = (dn9) view;
        wl0 wl0Var = (wl0) ggcVar.H;
        kp9 kp9Var = (kp9) ggcVar.I;
        pn9 pn9Var = dn9Var.d;
        boolean z2 = dn9Var.f != wl0Var;
        dn9Var.f = wl0Var;
        dn9Var.h = kp9Var;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            dn9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = zt9.r(pageblockdetails.title, null, true);
            if (!wl0Var.s) {
                wl0Var.s = true;
                wl0Var.r = r.length() == 0 || (zt9.q(0, r.length(), r) & 1) != 0;
            }
            pn9Var.setAutoBold(wl0Var.r);
            if (z2 || !String.valueOf(pn9Var.getText()).equals(zt9.l(pageblockdetails.title))) {
                pn9Var.setTextSilently(r);
                pn9Var.f();
            }
        }
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new dn9(context, ewbVar);
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
