// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qj9 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new qj9());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        rj9 rj9Var = (rj9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) yfcVar.H;
        int i = yfcVar.A;
        String str = (String) yfcVar.m;
        boolean z2 = yfcVar.e;
        rj9Var.getClass();
        ShapeDrawable K = svb.K(ul.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = ul.w1(charSequence, str, rj9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new vfc(ul.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        rj9Var.k(charSequence, 0, K);
        rj9Var.setChecked(z2);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        rj9 rj9Var = new rj9(0, nvbVar, context, false, false);
        rj9Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        rj9Var.c(svb.E8, svb.F8);
        rj9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        rj9Var.c.setTranslationX(ul.M(2.0f));
        rj9Var.a(2);
        rj9Var.setBackground(null);
        return rj9Var;
    }
}
