// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mu9 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new mu9());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        nu9 nu9Var = (nu9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) htcVar.H;
        int i = htcVar.A;
        String str = (String) htcVar.m;
        boolean z2 = htcVar.e;
        h8c h8cVar = nu9Var.S;
        yj9 yj9Var = nu9Var.c;
        lu9 lu9Var = nu9Var.g0;
        if (lu9Var == null || nu9Var.f0 != stargiftattributepattern.document.id) {
            nu9Var.f0 = stargiftattributepattern.document.id;
            if (lu9Var != null) {
                lu9Var.o(yj9Var);
            }
            lu9 lu9Var2 = new lu9(3, nu9Var.e0, stargiftattributepattern.document);
            nu9Var.g0 = lu9Var2;
            n9c.x(nu9Var, lu9Var2, l8c.y8, h8cVar, PorterDuff.Mode.SRC_IN);
        }
        if (yj9Var.isAttachedToWindow()) {
            nu9Var.g0.b(yj9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = cn.y1(charSequence, str, h8cVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new etc(cn.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        nu9Var.k(charSequence, 0, nu9Var.g0);
        nu9Var.setChecked(z2);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new nu9(i, h8cVar, context);
    }
}
