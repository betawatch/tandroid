// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ut9 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new ut9());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        vt9 vt9Var = (vt9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) lceVar.H;
        int i = lceVar.A;
        String str = (String) lceVar.m;
        boolean z2 = lceVar.e;
        vt9Var.getClass();
        ShapeDrawable I = ord.I(an.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = an.y1(charSequence, str, vt9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new ice(an.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        vt9Var.k(charSequence, 0, I);
        vt9Var.setChecked(z2);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        vt9 vt9Var = new vt9(0, krdVar, context, false, false);
        vt9Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        vt9Var.c(ord.y8, ord.z8);
        vt9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        vt9Var.c.setTranslationX(an.M(2.0f));
        vt9Var.a(2);
        vt9Var.setBackground(null);
        return vt9Var;
    }
}
