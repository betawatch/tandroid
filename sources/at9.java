// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class at9 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new at9());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        bt9 bt9Var = (bt9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) yrcVar.H;
        int i = yrcVar.A;
        String str = (String) yrcVar.m;
        boolean z2 = yrcVar.e;
        bt9Var.getClass();
        ShapeDrawable I = d7c.I(cn.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = cn.y1(charSequence, str, bt9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new vrc(cn.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        bt9Var.k(charSequence, 0, I);
        bt9Var.setChecked(z2);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        bt9 bt9Var = new bt9(0, z6cVar, context, false, false);
        bt9Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        bt9Var.c(d7c.y8, d7c.z8);
        bt9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        bt9Var.c.setTranslationX(cn.M(2.0f));
        bt9Var.a(2);
        bt9Var.setBackground(null);
        return bt9Var;
    }
}
