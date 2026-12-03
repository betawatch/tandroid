// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ji9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new ji9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ki9 ki9Var = (ki9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) cecVar.H;
        int i = cecVar.A;
        String str = (String) cecVar.m;
        boolean z2 = cecVar.e;
        o79 o79Var = ki9Var.c;
        ii9 ii9Var = ki9Var.b0;
        if (ii9Var == null || ki9Var.a0 != stargiftattributemodel.document.id) {
            ki9Var.a0 = stargiftattributemodel.document.id;
            if (ii9Var != null) {
                ii9Var.o(o79Var);
            }
            ki9Var.b0 = new ii9(3, ki9Var.W, stargiftattributemodel.document);
        }
        if (o79Var.isAttachedToWindow()) {
            ki9Var.b0.b(o79Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = pl.w1(charSequence, str, ki9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new zdc(pl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ki9Var.j(charSequence, 0, ki9Var.b0);
        ki9Var.setChecked(z2);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ki9(i, stbVar, context);
    }
}
