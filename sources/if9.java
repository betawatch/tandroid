// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class if9 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new if9());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        jf9 jf9Var = (jf9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ebcVar.H;
        int i = ebcVar.A;
        String str = (String) ebcVar.m;
        boolean z2 = ebcVar.e;
        jf9Var.getClass();
        ShapeDrawable K = brb.K(hm.L(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = hm.u1(charSequence, str, jf9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new bbc(hm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        jf9Var.j(charSequence, 0, K);
        jf9Var.setChecked(z2);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        jf9 jf9Var = new jf9(0, wqbVar, context, false, false);
        jf9Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        jf9Var.c(brb.E8, brb.F8);
        jf9Var.g(-1, PorterDuff.Mode.MULTIPLY);
        jf9Var.c.setTranslationX(hm.L(2.0f));
        jf9Var.a(2);
        jf9Var.setBackground(null);
        return jf9Var;
    }
}
