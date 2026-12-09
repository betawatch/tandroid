// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nk9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new nk9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ok9 ok9Var = (ok9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgcVar.H;
        int i = sgcVar.A;
        String str = (String) sgcVar.m;
        boolean z2 = sgcVar.e;
        ok9Var.getClass();
        ShapeDrawable K = nwb.K(bm.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, ok9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new pgc(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ok9Var.k(charSequence, 0, K);
        ok9Var.setChecked(z2);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        ok9 ok9Var = new ok9(0, iwbVar, context, false, false);
        ok9Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        ok9Var.c(nwb.E8, nwb.F8);
        ok9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        ok9Var.c.setTranslationX(bm.M(2.0f));
        ok9Var.a(2);
        ok9Var.setBackground(null);
        return ok9Var;
    }
}
