// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fk9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new fk9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        gk9 gk9Var = (gk9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ggcVar.H;
        int i = ggcVar.A;
        String str = (String) ggcVar.m;
        boolean z2 = ggcVar.e;
        gk9Var.getClass();
        ShapeDrawable K = jwb.K(am.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = am.x1(charSequence, str, gk9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new dgc(am.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        gk9Var.k(charSequence, 0, K);
        gk9Var.setChecked(z2);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        gk9 gk9Var = new gk9(0, ewbVar, context, false, false);
        gk9Var.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
        gk9Var.c(jwb.E8, jwb.F8);
        gk9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        gk9Var.c.setTranslationX(am.M(2.0f));
        gk9Var.a(2);
        gk9Var.setBackground(null);
        return gk9Var;
    }
}
