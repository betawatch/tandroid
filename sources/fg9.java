// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fg9 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new fg9());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        gg9 gg9Var = (gg9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) accVar.H;
        int i = accVar.A;
        String str = (String) accVar.m;
        boolean z2 = accVar.e;
        gg9Var.getClass();
        ShapeDrawable K = xrb.K(hl.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = hl.v1(charSequence, str, gg9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new xbc(hl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        gg9Var.j(charSequence, 0, K);
        gg9Var.setChecked(z2);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        gg9 gg9Var = new gg9(0, trbVar, context, false, false);
        gg9Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        gg9Var.c(xrb.E8, xrb.F8);
        gg9Var.g(-1, PorterDuff.Mode.MULTIPLY);
        gg9Var.c.setTranslationX(hl.M(2.0f));
        gg9Var.a(2);
        gg9Var.setBackground(null);
        return gg9Var;
    }
}
