// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kl9 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new kl9());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ll9 ll9Var = (ll9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) gicVar.H;
        int i = gicVar.A;
        String str = (String) gicVar.m;
        boolean z2 = gicVar.e;
        ll9Var.getClass();
        ShapeDrawable H = cyb.H(bm.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, ll9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new dic(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ll9Var.k(charSequence, 0, H);
        ll9Var.setChecked(z2);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        ll9 ll9Var = new ll9(0, yxbVar, context, false, false);
        ll9Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        ll9Var.c(cyb.y8, cyb.z8);
        ll9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        ll9Var.c.setTranslationX(bm.M(2.0f));
        ll9Var.a(2);
        ll9Var.setBackground(null);
        return ll9Var;
    }
}
