// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hn9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new hn9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        in9 in9Var = (in9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ykcVar.H;
        int i = ykcVar.A;
        String str = (String) ykcVar.m;
        boolean z2 = ykcVar.e;
        in9Var.getClass();
        ShapeDrawable I = p0c.I(bm.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.y1(charSequence, str, in9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new vkc(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        in9Var.k(charSequence, 0, I);
        in9Var.setChecked(z2);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        in9 in9Var = new in9(0, k0cVar, context, false, false);
        in9Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        in9Var.c(p0c.y8, p0c.z8);
        in9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        in9Var.c.setTranslationX(bm.M(2.0f));
        in9Var.a(2);
        in9Var.setBackground(null);
        return in9Var;
    }
}
