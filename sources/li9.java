// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class li9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new li9());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        mi9 mi9Var = (mi9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) becVar.H;
        int i = becVar.A;
        String str = (String) becVar.m;
        boolean z2 = becVar.e;
        rtb rtbVar = mi9Var.P;
        n79 n79Var = mi9Var.c;
        ki9 ki9Var = mi9Var.b0;
        if (ki9Var == null || mi9Var.a0 != stargiftattributepattern.document.id) {
            mi9Var.a0 = stargiftattributepattern.document.id;
            if (ki9Var != null) {
                ki9Var.o(n79Var);
            }
            ki9 ki9Var2 = new ki9(3, mi9Var.W, stargiftattributepattern.document);
            mi9Var.b0 = ki9Var2;
            uub.x(mi9Var, ki9Var2, wtb.E8, rtbVar, PorterDuff.Mode.SRC_IN);
        }
        if (n79Var.isAttachedToWindow()) {
            mi9Var.b0.b(n79Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = ol.v1(charSequence, str, rtbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new ydc(ol.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        mi9Var.j(charSequence, 0, mi9Var.b0);
        mi9Var.setChecked(z2);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new mi9(i, rtbVar, context);
    }
}
