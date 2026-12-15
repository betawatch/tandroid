// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sl9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new sl9());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        tl9 tl9Var = (tl9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) iicVar.H;
        int i = iicVar.A;
        String str = (String) iicVar.m;
        boolean z2 = iicVar.e;
        hb9 hb9Var = tl9Var.c;
        rl9 rl9Var = tl9Var.d0;
        if (rl9Var == null || tl9Var.c0 != stargiftattributemodel.document.id) {
            tl9Var.c0 = stargiftattributemodel.document.id;
            if (rl9Var != null) {
                rl9Var.o(hb9Var);
            }
            tl9Var.d0 = new rl9(3, tl9Var.b0, stargiftattributemodel.document);
        }
        if (hb9Var.isAttachedToWindow()) {
            tl9Var.d0.b(hb9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, tl9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new fic(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        tl9Var.k(charSequence, 0, tl9Var.d0);
        tl9Var.setChecked(z2);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new tl9(i, aybVar, context);
    }
}
