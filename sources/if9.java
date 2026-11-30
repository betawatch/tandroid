// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class if9 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new if9());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        jf9 jf9Var = (jf9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) tacVar.H;
        int i = tacVar.A;
        String str = (String) tacVar.m;
        boolean z2 = tacVar.e;
        m49 m49Var = jf9Var.c;
        hf9 hf9Var = jf9Var.b0;
        if (hf9Var == null || jf9Var.a0 != stargiftattributemodel.document.id) {
            jf9Var.a0 = stargiftattributemodel.document.id;
            if (hf9Var != null) {
                hf9Var.o(m49Var);
            }
            jf9Var.b0 = new hf9(3, jf9Var.W, stargiftattributemodel.document);
        }
        if (m49Var.isAttachedToWindow()) {
            jf9Var.b0.b(m49Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, jf9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new qac(gl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        jf9Var.j(charSequence, 0, jf9Var.b0);
        jf9Var.setChecked(z2);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new jf9(i, kqbVar, context);
    }
}
