// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mk9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new mk9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        nk9 nk9Var = (nk9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ggcVar.H;
        int i = ggcVar.A;
        String str = (String) ggcVar.m;
        boolean z2 = ggcVar.e;
        ca9 ca9Var = nk9Var.c;
        lk9 lk9Var = nk9Var.d0;
        if (lk9Var == null || nk9Var.c0 != stargiftattributemodel.document.id) {
            nk9Var.c0 = stargiftattributemodel.document.id;
            if (lk9Var != null) {
                lk9Var.o(ca9Var);
            }
            nk9Var.d0 = new lk9(3, nk9Var.b0, stargiftattributemodel.document);
        }
        if (ca9Var.isAttachedToWindow()) {
            nk9Var.d0.b(ca9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = am.x1(charSequence, str, nk9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new dgc(am.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        nk9Var.k(charSequence, 0, nk9Var.d0);
        nk9Var.setChecked(z2);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new nk9(i, ewbVar, context);
    }
}
