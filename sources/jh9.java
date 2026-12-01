// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jh9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new jh9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        kh9 kh9Var = (kh9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) fdcVar.H;
        int i = fdcVar.A;
        String str = (String) fdcVar.m;
        boolean z2 = fdcVar.e;
        kh9Var.getClass();
        ShapeDrawable K = ctb.K(gl.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, kh9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new cdc(gl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        kh9Var.j(charSequence, 0, K);
        kh9Var.setChecked(z2);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        kh9 kh9Var = new kh9(0, ysbVar, context, false, false);
        kh9Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        kh9Var.c(ctb.E8, ctb.F8);
        kh9Var.g(-1, PorterDuff.Mode.MULTIPLY);
        kh9Var.c.setTranslationX(gl.M(2.0f));
        kh9Var.a(2);
        kh9Var.setBackground(null);
        return kh9Var;
    }
}
