// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class jh9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new jh9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        kh9 kh9Var = (kh9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) hdcVar.H;
        int i = hdcVar.A;
        String str = (String) hdcVar.m;
        boolean z2 = hdcVar.e;
        kh9Var.getClass();
        ShapeDrawable K = etb.K(gl.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, kh9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new edc(gl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        kh9Var.j(charSequence, 0, K);
        kh9Var.setChecked(z2);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        kh9 kh9Var = new kh9(0, atbVar, context, false, false);
        kh9Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        kh9Var.c(etb.E8, etb.F8);
        kh9Var.g(-1, PorterDuff.Mode.MULTIPLY);
        kh9Var.c.setTranslationX(gl.M(2.0f));
        kh9Var.a(2);
        kh9Var.setBackground(null);
        return kh9Var;
    }
}
