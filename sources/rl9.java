// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rl9 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new rl9());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        sl9 sl9Var = (sl9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) gicVar.H;
        int i = gicVar.A;
        String str = (String) gicVar.m;
        boolean z2 = gicVar.e;
        gb9 gb9Var = sl9Var.c;
        ql9 ql9Var = sl9Var.d0;
        if (ql9Var == null || sl9Var.c0 != stargiftattributemodel.document.id) {
            sl9Var.c0 = stargiftattributemodel.document.id;
            if (ql9Var != null) {
                ql9Var.o(gb9Var);
            }
            sl9Var.d0 = new ql9(3, sl9Var.b0, stargiftattributemodel.document);
        }
        if (gb9Var.isAttachedToWindow()) {
            sl9Var.d0.b(gb9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, sl9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new dic(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        sl9Var.k(charSequence, 0, sl9Var.d0);
        sl9Var.setChecked(z2);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new sl9(i, yxbVar, context);
    }
}
