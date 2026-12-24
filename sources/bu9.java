// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bu9 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new bu9());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        cu9 cu9Var = (cu9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) htcVar.H;
        int i = htcVar.A;
        String str = (String) htcVar.m;
        boolean z2 = htcVar.e;
        cu9Var.getClass();
        ShapeDrawable I = l8c.I(cn.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = cn.y1(charSequence, str, cu9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new etc(cn.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        cu9Var.k(charSequence, 0, I);
        cu9Var.setChecked(z2);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        cu9 cu9Var = new cu9(0, h8cVar, context, false, false);
        cu9Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        cu9Var.c(l8c.y8, l8c.z8);
        cu9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        cu9Var.c.setTranslationX(cn.M(2.0f));
        cu9Var.a(2);
        cu9Var.setBackground(null);
        return cu9Var;
    }
}
