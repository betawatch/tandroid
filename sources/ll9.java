// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ll9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new ll9());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ml9 ml9Var = (ml9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) iicVar.H;
        int i = iicVar.A;
        String str = (String) iicVar.m;
        boolean z2 = iicVar.e;
        ml9Var.getClass();
        ShapeDrawable H = eyb.H(bm.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, ml9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new fic(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ml9Var.k(charSequence, 0, H);
        ml9Var.setChecked(z2);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        ml9 ml9Var = new ml9(0, aybVar, context, false, false);
        ml9Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        ml9Var.c(eyb.y8, eyb.z8);
        ml9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        ml9Var.c.setTranslationX(bm.M(2.0f));
        ml9Var.a(2);
        ml9Var.setBackground(null);
        return ml9Var;
    }
}
