// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class kk9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new kk9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        lk9 lk9Var = (lk9) view;
        xk0 xk0Var = (xk0) hdcVar.H;
        rm9 rm9Var = (rm9) hdcVar.I;
        xk9 xk9Var = lk9Var.d;
        boolean z2 = lk9Var.f != xk0Var;
        lk9Var.f = xk0Var;
        lk9Var.h = rm9Var;
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            lk9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = gr9.r(pageblockdetails.title, null, true);
            if (!xk0Var.s) {
                xk0Var.s = true;
                xk0Var.r = r.length() == 0 || (gr9.q(0, r.length(), r) & 1) != 0;
            }
            xk9Var.setAutoBold(xk0Var.r);
            if (z2 || !String.valueOf(xk9Var.getText()).equals(gr9.l(pageblockdetails.title))) {
                xk9Var.setTextSilently(r);
                xk9Var.f();
            }
        }
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new lk9(context, atbVar);
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
