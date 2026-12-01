// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class jk9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new jk9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        kk9 kk9Var = (kk9) view;
        xk0 xk0Var = (xk0) fdcVar.H;
        qm9 qm9Var = (qm9) fdcVar.I;
        wk9 wk9Var = kk9Var.d;
        boolean z2 = kk9Var.f != xk0Var;
        kk9Var.f = xk0Var;
        kk9Var.h = qm9Var;
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            kk9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = fr9.r(pageblockdetails.title, null, true);
            if (!xk0Var.s) {
                xk0Var.s = true;
                xk0Var.r = r.length() == 0 || (fr9.q(0, r.length(), r) & 1) != 0;
            }
            wk9Var.setAutoBold(xk0Var.r);
            if (z2 || !String.valueOf(wk9Var.getText()).equals(fr9.l(pageblockdetails.title))) {
                wk9Var.setTextSilently(r);
                wk9Var.f();
            }
        }
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new kk9(context, ysbVar);
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
