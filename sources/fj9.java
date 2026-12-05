// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fj9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new fj9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        gj9 gj9Var = (gj9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) rfcVar.H;
        int i = rfcVar.A;
        String str = (String) rfcVar.m;
        boolean z2 = rfcVar.e;
        gj9Var.getClass();
        ShapeDrawable K = lvb.K(pl.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = pl.w1(charSequence, str, gj9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new ofc(pl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        gj9Var.j(charSequence, 0, K);
        gj9Var.setChecked(z2);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        gj9 gj9Var = new gj9(0, hvbVar, context, false, false);
        gj9Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        gj9Var.c(lvb.E8, lvb.F8);
        gj9Var.g(-1, PorterDuff.Mode.MULTIPLY);
        gj9Var.c.setTranslationX(pl.M(2.0f));
        gj9Var.a(2);
        gj9Var.setBackground(null);
        return gj9Var;
    }
}
