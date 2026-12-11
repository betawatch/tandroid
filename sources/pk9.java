// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pk9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new pk9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        qk9 qk9Var = (qk9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ggcVar.H;
        int i = ggcVar.A;
        String str = (String) ggcVar.m;
        boolean z2 = ggcVar.e;
        ewb ewbVar = qk9Var.P;
        ca9 ca9Var = qk9Var.c;
        ok9 ok9Var = qk9Var.d0;
        if (ok9Var == null || qk9Var.c0 != stargiftattributepattern.document.id) {
            qk9Var.c0 = stargiftattributepattern.document.id;
            if (ok9Var != null) {
                ok9Var.o(ca9Var);
            }
            ok9 ok9Var2 = new ok9(3, qk9Var.b0, stargiftattributepattern.document);
            qk9Var.d0 = ok9Var2;
            hxb.x(qk9Var, ok9Var2, jwb.E8, ewbVar, PorterDuff.Mode.SRC_IN);
        }
        if (ca9Var.isAttachedToWindow()) {
            qk9Var.d0.b(ca9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = am.x1(charSequence, str, ewbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new dgc(am.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        qk9Var.k(charSequence, 0, qk9Var.d0);
        qk9Var.setChecked(z2);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new qk9(i, ewbVar, context);
    }
}
