// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hl9 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new hl9());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        il9 il9Var = (il9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) zhcVar.H;
        int i = zhcVar.A;
        String str = (String) zhcVar.m;
        boolean z2 = zhcVar.e;
        il9Var.getClass();
        ShapeDrawable H = vxb.H(bm.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, il9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new whc(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        il9Var.k(charSequence, 0, H);
        il9Var.setChecked(z2);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        il9 il9Var = new il9(0, rxbVar, context, false, false);
        il9Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        il9Var.c(vxb.y8, vxb.z8);
        il9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        il9Var.c.setTranslationX(bm.M(2.0f));
        il9Var.a(2);
        il9Var.setBackground(null);
        return il9Var;
    }
}
