// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class gq9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new gq9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        TL_iv.RichText richText;
        hq9 hq9Var = (hq9) view;
        xk0 xk0Var = (xk0) fdcVar.H;
        fq9 fq9Var = (fq9) fdcVar.I;
        wk9 wk9Var = hq9Var.r;
        hq9Var.a = xk0Var;
        hq9Var.s = fq9Var;
        hq9Var.f(gl.M(16.0f), gl.M(1.0f), gl.M(16.0f), gl.M(8.0f));
        hq9Var.c(xk0Var);
        if (fq9Var != null) {
            richText = (TL_iv.RichText) ((om9) fq9Var).a.u3.get(Long.valueOf(xk0Var.t));
        } else {
            richText = null;
        }
        if (String.valueOf(wk9Var.getText()).equals(fr9.l(richText))) {
            return;
        }
        wk9Var.setTextSilently(zw3.m(fr9.r(richText, null, true), wk9Var.getPaint().getFontMetricsInt(), false, null, 0));
        wk9Var.f();
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new hq9(context, ysbVar);
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
