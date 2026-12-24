// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class iq9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new iq9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        jq9 jq9Var = (jq9) view;
        vl0 vl0Var = (vl0) ykcVar.H;
        qs9 qs9Var = (qs9) ykcVar.I;
        wq9 wq9Var = jq9Var.d;
        boolean z2 = jq9Var.f != vl0Var;
        jq9Var.f = vl0Var;
        jq9Var.h = qs9Var;
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            jq9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = fx9.r(pageblockdetails.title, null, true);
            if (!vl0Var.s) {
                vl0Var.s = true;
                vl0Var.r = r.length() == 0 || (fx9.q(0, r.length(), r) & 1) != 0;
            }
            wq9Var.setAutoBold(vl0Var.r);
            if (z2 || !String.valueOf(wq9Var.getText()).equals(fx9.l(pageblockdetails.title))) {
                wq9Var.setTextSilently(r);
                wq9Var.f();
            }
        }
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new jq9(context, k0cVar);
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
