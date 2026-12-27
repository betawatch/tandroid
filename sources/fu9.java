// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fu9 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new fu9());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        gu9 gu9Var = (gu9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) lceVar.H;
        int i = lceVar.A;
        String str = (String) lceVar.m;
        boolean z2 = lceVar.e;
        krd krdVar = gu9Var.S;
        tj9 tj9Var = gu9Var.c;
        eu9 eu9Var = gu9Var.g0;
        if (eu9Var == null || gu9Var.f0 != stargiftattributepattern.document.id) {
            gu9Var.f0 = stargiftattributepattern.document.id;
            if (eu9Var != null) {
                eu9Var.o(tj9Var);
            }
            eu9 eu9Var2 = new eu9(3, gu9Var.e0, stargiftattributepattern.document);
            gu9Var.g0 = eu9Var2;
            qsd.x(gu9Var, eu9Var2, ord.y8, krdVar, PorterDuff.Mode.SRC_IN);
        }
        if (tj9Var.isAttachedToWindow()) {
            gu9Var.g0.b(tj9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = an.y1(charSequence, str, krdVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new ice(an.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        gu9Var.k(charSequence, 0, gu9Var.g0);
        gu9Var.setChecked(z2);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new gu9(i, krdVar, context);
    }
}
