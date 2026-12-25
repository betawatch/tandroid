// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lt9 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new lt9());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        mt9 mt9Var = (mt9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) yrcVar.H;
        int i = yrcVar.A;
        String str = (String) yrcVar.m;
        boolean z2 = yrcVar.e;
        z6c z6cVar = mt9Var.S;
        yi9 yi9Var = mt9Var.c;
        kt9 kt9Var = mt9Var.g0;
        if (kt9Var == null || mt9Var.f0 != stargiftattributepattern.document.id) {
            mt9Var.f0 = stargiftattributepattern.document.id;
            if (kt9Var != null) {
                kt9Var.o(yi9Var);
            }
            kt9 kt9Var2 = new kt9(3, mt9Var.e0, stargiftattributepattern.document);
            mt9Var.g0 = kt9Var2;
            f8c.x(mt9Var, kt9Var2, d7c.y8, z6cVar, PorterDuff.Mode.SRC_IN);
        }
        if (yi9Var.isAttachedToWindow()) {
            mt9Var.g0.b(yi9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = cn.y1(charSequence, str, z6cVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new vrc(cn.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        mt9Var.k(charSequence, 0, mt9Var.g0);
        mt9Var.setChecked(z2);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new mt9(i, z6cVar, context);
    }
}
