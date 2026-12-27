// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gt9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new gt9());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ht9 ht9Var = (ht9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) zaeVar.H;
        int i = zaeVar.A;
        String str = (String) zaeVar.m;
        boolean z2 = zaeVar.e;
        bqd bqdVar = ht9Var.S;
        ti9 ti9Var = ht9Var.c;
        ft9 ft9Var = ht9Var.g0;
        if (ft9Var == null || ht9Var.f0 != stargiftattributepattern.document.id) {
            ht9Var.f0 = stargiftattributepattern.document.id;
            if (ft9Var != null) {
                ft9Var.o(ti9Var);
            }
            ft9 ft9Var2 = new ft9(3, ht9Var.e0, stargiftattributepattern.document);
            ht9Var.g0 = ft9Var2;
            hrd.x(ht9Var, ft9Var2, fqd.y8, bqdVar, PorterDuff.Mode.SRC_IN);
        }
        if (ti9Var.isAttachedToWindow()) {
            ht9Var.g0.b(ti9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = an.y1(charSequence, str, bqdVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new wae(an.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ht9Var.k(charSequence, 0, ht9Var.g0);
        ht9Var.setChecked(z2);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new ht9(i, bqdVar, context);
    }
}
