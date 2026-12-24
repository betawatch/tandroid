// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qn9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new qn9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        rn9 rn9Var = (rn9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ykcVar.H;
        int i = ykcVar.A;
        String str = (String) ykcVar.m;
        boolean z2 = ykcVar.e;
        fd9 fd9Var = rn9Var.c;
        pn9 pn9Var = rn9Var.d0;
        if (pn9Var == null || rn9Var.c0 != stargiftattributemodel.document.id) {
            rn9Var.c0 = stargiftattributemodel.document.id;
            if (pn9Var != null) {
                pn9Var.o(fd9Var);
            }
            rn9Var.d0 = new pn9(3, rn9Var.b0, stargiftattributemodel.document);
        }
        if (fd9Var.isAttachedToWindow()) {
            rn9Var.d0.b(fd9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.y1(charSequence, str, rn9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new vkc(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        rn9Var.k(charSequence, 0, rn9Var.d0);
        rn9Var.setChecked(z2);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new rn9(i, k0cVar, context);
    }
}
