// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class mi9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new mi9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ni9 ni9Var = (ni9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) cecVar.H;
        int i = cecVar.A;
        String str = (String) cecVar.m;
        boolean z2 = cecVar.e;
        stb stbVar = ni9Var.P;
        o79 o79Var = ni9Var.c;
        li9 li9Var = ni9Var.b0;
        if (li9Var == null || ni9Var.a0 != stargiftattributepattern.document.id) {
            ni9Var.a0 = stargiftattributepattern.document.id;
            if (li9Var != null) {
                li9Var.o(o79Var);
            }
            li9 li9Var2 = new li9(3, ni9Var.W, stargiftattributepattern.document);
            ni9Var.b0 = li9Var2;
            uub.x(ni9Var, li9Var2, wtb.E8, stbVar, PorterDuff.Mode.SRC_IN);
        }
        if (o79Var.isAttachedToWindow()) {
            ni9Var.b0.b(o79Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = pl.w1(charSequence, str, stbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new zdc(pl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ni9Var.j(charSequence, 0, ni9Var.b0);
        ni9Var.setChecked(z2);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ni9(i, stbVar, context);
    }
}
