// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ju9 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new ju9());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ku9 ku9Var = (ku9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) htcVar.H;
        int i = htcVar.A;
        String str = (String) htcVar.m;
        boolean z2 = htcVar.e;
        yj9 yj9Var = ku9Var.c;
        iu9 iu9Var = ku9Var.g0;
        if (iu9Var == null || ku9Var.f0 != stargiftattributemodel.document.id) {
            ku9Var.f0 = stargiftattributemodel.document.id;
            if (iu9Var != null) {
                iu9Var.o(yj9Var);
            }
            ku9Var.g0 = new iu9(3, ku9Var.e0, stargiftattributemodel.document);
        }
        if (yj9Var.isAttachedToWindow()) {
            ku9Var.g0.b(yj9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = cn.y1(charSequence, str, ku9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new etc(cn.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ku9Var.k(charSequence, 0, ku9Var.g0);
        ku9Var.setChecked(z2);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new ku9(i, h8cVar, context);
    }
}
