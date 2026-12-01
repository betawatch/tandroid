// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class th9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new th9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        uh9 uh9Var = (uh9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) hdcVar.H;
        int i = hdcVar.A;
        String str = (String) hdcVar.m;
        boolean z2 = hdcVar.e;
        w69 w69Var = uh9Var.c;
        sh9 sh9Var = uh9Var.b0;
        if (sh9Var == null || uh9Var.a0 != stargiftattributemodel.document.id) {
            uh9Var.a0 = stargiftattributemodel.document.id;
            if (sh9Var != null) {
                sh9Var.o(w69Var);
            }
            uh9Var.b0 = new sh9(3, uh9Var.W, stargiftattributemodel.document);
        }
        if (w69Var.isAttachedToWindow()) {
            uh9Var.b0.b(w69Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, uh9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new edc(gl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        uh9Var.j(charSequence, 0, uh9Var.b0);
        uh9Var.setChecked(z2);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new uh9(i, atbVar, context);
    }
}
