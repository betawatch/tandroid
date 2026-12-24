// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class hw9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new hw9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        TL_iv.RichText richText;
        iw9 iw9Var = (iw9) view;
        vl0 vl0Var = (vl0) ykcVar.H;
        gw9 gw9Var = (gw9) ykcVar.I;
        wq9 wq9Var = iw9Var.r;
        iw9Var.a = vl0Var;
        iw9Var.s = gw9Var;
        iw9Var.f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        iw9Var.c(vl0Var);
        if (gw9Var != null) {
            richText = (TL_iv.RichText) ((os9) gw9Var).a.u3.get(Long.valueOf(vl0Var.t));
        } else {
            richText = null;
        }
        if (String.valueOf(wq9Var.getText()).equals(fx9.l(richText))) {
            return;
        }
        wq9Var.setTextSilently(sy3.m(fx9.r(richText, null, true), wq9Var.getPaint().getFontMetricsInt(), false, null, 0));
        wq9Var.f();
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new iw9(context, k0cVar);
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
