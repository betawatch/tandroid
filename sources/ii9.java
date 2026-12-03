// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ii9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new ii9());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ji9 ji9Var = (ji9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) becVar.H;
        int i = becVar.A;
        String str = (String) becVar.m;
        boolean z2 = becVar.e;
        n79 n79Var = ji9Var.c;
        hi9 hi9Var = ji9Var.b0;
        if (hi9Var == null || ji9Var.a0 != stargiftattributemodel.document.id) {
            ji9Var.a0 = stargiftattributemodel.document.id;
            if (hi9Var != null) {
                hi9Var.o(n79Var);
            }
            ji9Var.b0 = new hi9(3, ji9Var.W, stargiftattributemodel.document);
        }
        if (n79Var.isAttachedToWindow()) {
            ji9Var.b0.b(n79Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = ol.v1(charSequence, str, ji9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new ydc(ol.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ji9Var.j(charSequence, 0, ji9Var.b0);
        ji9Var.setChecked(z2);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new ji9(i, rtbVar, context);
    }
}
