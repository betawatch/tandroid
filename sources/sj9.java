// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sj9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new sj9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        tj9 tj9Var = (tj9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) rfcVar.H;
        int i = rfcVar.A;
        String str = (String) rfcVar.m;
        boolean z2 = rfcVar.e;
        hvb hvbVar = tj9Var.P;
        x89 x89Var = tj9Var.c;
        rj9 rj9Var = tj9Var.b0;
        if (rj9Var == null || tj9Var.a0 != stargiftattributepattern.document.id) {
            tj9Var.a0 = stargiftattributepattern.document.id;
            if (rj9Var != null) {
                rj9Var.o(x89Var);
            }
            rj9 rj9Var2 = new rj9(3, tj9Var.W, stargiftattributepattern.document);
            tj9Var.b0 = rj9Var2;
            jwb.x(tj9Var, rj9Var2, lvb.E8, hvbVar, PorterDuff.Mode.SRC_IN);
        }
        if (x89Var.isAttachedToWindow()) {
            tj9Var.b0.b(x89Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = pl.w1(charSequence, str, hvbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new ofc(pl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        tj9Var.j(charSequence, 0, tj9Var.b0);
        tj9Var.setChecked(z2);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new tj9(i, hvbVar, context);
    }
}
