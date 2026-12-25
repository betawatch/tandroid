// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class it9 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new it9());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        jt9 jt9Var = (jt9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) yrcVar.H;
        int i = yrcVar.A;
        String str = (String) yrcVar.m;
        boolean z2 = yrcVar.e;
        yi9 yi9Var = jt9Var.c;
        ht9 ht9Var = jt9Var.g0;
        if (ht9Var == null || jt9Var.f0 != stargiftattributemodel.document.id) {
            jt9Var.f0 = stargiftattributemodel.document.id;
            if (ht9Var != null) {
                ht9Var.o(yi9Var);
            }
            jt9Var.g0 = new ht9(3, jt9Var.e0, stargiftattributemodel.document);
        }
        if (yi9Var.isAttachedToWindow()) {
            jt9Var.g0.b(yi9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = cn.y1(charSequence, str, jt9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new vrc(cn.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        jt9Var.k(charSequence, 0, jt9Var.g0);
        jt9Var.setChecked(z2);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new jt9(i, z6cVar, context);
    }
}
