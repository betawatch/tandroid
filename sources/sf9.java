// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sf9 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new sf9());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        tf9 tf9Var = (tf9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ebcVar.H;
        int i = ebcVar.A;
        String str = (String) ebcVar.m;
        boolean z2 = ebcVar.e;
        t49 t49Var = tf9Var.c;
        rf9 rf9Var = tf9Var.b0;
        if (rf9Var == null || tf9Var.a0 != stargiftattributemodel.document.id) {
            tf9Var.a0 = stargiftattributemodel.document.id;
            if (rf9Var != null) {
                rf9Var.o(t49Var);
            }
            tf9Var.b0 = new rf9(3, tf9Var.W, stargiftattributemodel.document);
        }
        if (t49Var.isAttachedToWindow()) {
            tf9Var.b0.b(t49Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = hm.u1(charSequence, str, tf9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new bbc(hm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        tf9Var.j(charSequence, 0, tf9Var.b0);
        tf9Var.setChecked(z2);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new tf9(i, wqbVar, context);
    }
}
