// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dt9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new dt9());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        et9 et9Var = (et9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) zaeVar.H;
        int i = zaeVar.A;
        String str = (String) zaeVar.m;
        boolean z2 = zaeVar.e;
        ti9 ti9Var = et9Var.c;
        ct9 ct9Var = et9Var.g0;
        if (ct9Var == null || et9Var.f0 != stargiftattributemodel.document.id) {
            et9Var.f0 = stargiftattributemodel.document.id;
            if (ct9Var != null) {
                ct9Var.o(ti9Var);
            }
            et9Var.g0 = new ct9(3, et9Var.e0, stargiftattributemodel.document);
        }
        if (ti9Var.isAttachedToWindow()) {
            et9Var.g0.b(ti9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = an.y1(charSequence, str, et9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new wae(an.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        et9Var.k(charSequence, 0, et9Var.g0);
        et9Var.setChecked(z2);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new et9(i, bqdVar, context);
    }
}
