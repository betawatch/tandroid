// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pj9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new pj9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        qj9 qj9Var = (qj9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) rfcVar.H;
        int i = rfcVar.A;
        String str = (String) rfcVar.m;
        boolean z2 = rfcVar.e;
        x89 x89Var = qj9Var.c;
        oj9 oj9Var = qj9Var.b0;
        if (oj9Var == null || qj9Var.a0 != stargiftattributemodel.document.id) {
            qj9Var.a0 = stargiftattributemodel.document.id;
            if (oj9Var != null) {
                oj9Var.o(x89Var);
            }
            qj9Var.b0 = new oj9(3, qj9Var.W, stargiftattributemodel.document);
        }
        if (x89Var.isAttachedToWindow()) {
            qj9Var.b0.b(x89Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = pl.w1(charSequence, str, qj9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new ofc(pl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        qj9Var.j(charSequence, 0, qj9Var.b0);
        qj9Var.setChecked(z2);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new qj9(i, hvbVar, context);
    }
}
