// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class iq9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new iq9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        TL_iv.RichText richText;
        jq9 jq9Var = (jq9) view;
        xk0 xk0Var = (xk0) hdcVar.H;
        hq9 hq9Var = (hq9) hdcVar.I;
        xk9 xk9Var = jq9Var.r;
        jq9Var.a = xk0Var;
        jq9Var.s = hq9Var;
        jq9Var.f(gl.M(16.0f), gl.M(1.0f), gl.M(16.0f), gl.M(8.0f));
        jq9Var.c(xk0Var);
        if (hq9Var != null) {
            richText = (TL_iv.RichText) ((pm9) hq9Var).a.u3.get(Long.valueOf(xk0Var.t));
        } else {
            richText = null;
        }
        if (String.valueOf(xk9Var.getText()).equals(gr9.l(richText))) {
            return;
        }
        xk9Var.setTextSilently(yw3.m(gr9.r(richText, null, true), xk9Var.getPaint().getFontMetricsInt(), false, null, 0));
        xk9Var.f();
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new jq9(context, atbVar);
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
