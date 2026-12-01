// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class th9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new th9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        uh9 uh9Var = (uh9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) fdcVar.H;
        int i = fdcVar.A;
        String str = (String) fdcVar.m;
        boolean z2 = fdcVar.e;
        u69 u69Var = uh9Var.c;
        sh9 sh9Var = uh9Var.b0;
        if (sh9Var == null || uh9Var.a0 != stargiftattributemodel.document.id) {
            uh9Var.a0 = stargiftattributemodel.document.id;
            if (sh9Var != null) {
                sh9Var.o(u69Var);
            }
            uh9Var.b0 = new sh9(3, uh9Var.W, stargiftattributemodel.document);
        }
        if (u69Var.isAttachedToWindow()) {
            uh9Var.b0.b(u69Var);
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
            spannableStringBuilder.setSpan(new cdc(gl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        uh9Var.j(charSequence, 0, uh9Var.b0);
        uh9Var.setChecked(z2);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new uh9(i, ysbVar, context);
    }
}
