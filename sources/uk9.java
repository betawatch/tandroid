// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uk9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new uk9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        vk9 vk9Var = (vk9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) sgcVar.H;
        int i = sgcVar.A;
        String str = (String) sgcVar.m;
        boolean z2 = sgcVar.e;
        la9 la9Var = vk9Var.c;
        tk9 tk9Var = vk9Var.d0;
        if (tk9Var == null || vk9Var.c0 != stargiftattributemodel.document.id) {
            vk9Var.c0 = stargiftattributemodel.document.id;
            if (tk9Var != null) {
                tk9Var.o(la9Var);
            }
            vk9Var.d0 = new tk9(3, vk9Var.b0, stargiftattributemodel.document);
        }
        if (la9Var.isAttachedToWindow()) {
            vk9Var.d0.b(la9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, vk9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new pgc(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        vk9Var.k(charSequence, 0, vk9Var.d0);
        vk9Var.setChecked(z2);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new vk9(i, iwbVar, context);
    }
}
