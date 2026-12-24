// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tn9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new tn9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        un9 un9Var = (un9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ykcVar.H;
        int i = ykcVar.A;
        String str = (String) ykcVar.m;
        boolean z2 = ykcVar.e;
        k0c k0cVar = un9Var.P;
        fd9 fd9Var = un9Var.c;
        sn9 sn9Var = un9Var.d0;
        if (sn9Var == null || un9Var.c0 != stargiftattributepattern.document.id) {
            un9Var.c0 = stargiftattributepattern.document.id;
            if (sn9Var != null) {
                sn9Var.o(fd9Var);
            }
            sn9 sn9Var2 = new sn9(3, un9Var.b0, stargiftattributepattern.document);
            un9Var.d0 = sn9Var2;
            r1c.x(un9Var, sn9Var2, p0c.y8, k0cVar, PorterDuff.Mode.SRC_IN);
        }
        if (fd9Var.isAttachedToWindow()) {
            un9Var.d0.b(fd9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.y1(charSequence, str, k0cVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new vkc(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        un9Var.k(charSequence, 0, un9Var.d0);
        un9Var.setChecked(z2);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new un9(i, k0cVar, context);
    }
}
