// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cu9 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new cu9());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        du9 du9Var = (du9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) lceVar.H;
        int i = lceVar.A;
        String str = (String) lceVar.m;
        boolean z2 = lceVar.e;
        tj9 tj9Var = du9Var.c;
        bu9 bu9Var = du9Var.g0;
        if (bu9Var == null || du9Var.f0 != stargiftattributemodel.document.id) {
            du9Var.f0 = stargiftattributemodel.document.id;
            if (bu9Var != null) {
                bu9Var.o(tj9Var);
            }
            du9Var.g0 = new bu9(3, du9Var.e0, stargiftattributemodel.document);
        }
        if (tj9Var.isAttachedToWindow()) {
            du9Var.g0.b(tj9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = an.y1(charSequence, str, du9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new ice(an.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        du9Var.k(charSequence, 0, du9Var.g0);
        du9Var.setChecked(z2);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new du9(i, krdVar, context);
    }
}
