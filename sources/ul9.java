// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ul9 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new ul9());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        vl9 vl9Var = (vl9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) gicVar.H;
        int i = gicVar.A;
        String str = (String) gicVar.m;
        boolean z2 = gicVar.e;
        yxb yxbVar = vl9Var.P;
        gb9 gb9Var = vl9Var.c;
        tl9 tl9Var = vl9Var.d0;
        if (tl9Var == null || vl9Var.c0 != stargiftattributepattern.document.id) {
            vl9Var.c0 = stargiftattributepattern.document.id;
            if (tl9Var != null) {
                tl9Var.o(gb9Var);
            }
            tl9 tl9Var2 = new tl9(3, vl9Var.b0, stargiftattributepattern.document);
            vl9Var.d0 = tl9Var2;
            ezb.x(vl9Var, tl9Var2, cyb.y8, yxbVar, PorterDuff.Mode.SRC_IN);
        }
        if (gb9Var.isAttachedToWindow()) {
            vl9Var.d0.b(gb9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, yxbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new dic(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        vl9Var.k(charSequence, 0, vl9Var.d0);
        vl9Var.setChecked(z2);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new vl9(i, yxbVar, context);
    }
}
