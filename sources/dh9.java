// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dh9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new dh9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        eh9 eh9Var = (eh9) view;
        vwc vwcVar = (vwc) affVar.H;
        int i = affVar.A;
        String str = (String) affVar.m;
        boolean z2 = affVar.e;
        d79 d79Var = eh9Var.c;
        ch9 ch9Var = eh9Var.g0;
        if (ch9Var == null || eh9Var.f0 != vwcVar.document.id) {
            eh9Var.f0 = vwcVar.document.id;
            if (ch9Var != null) {
                ch9Var.o(d79Var);
            }
            eh9Var.g0 = new ch9(3, eh9Var.e0, vwcVar.document);
        }
        if (d79Var.isAttachedToWindow()) {
            eh9Var.g0.b(d79Var);
        }
        CharSequence charSequence = vwcVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = pm.y1(charSequence, str, eh9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new xef(pm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        eh9Var.k(charSequence, 0, eh9Var.g0);
        eh9Var.setChecked(z2);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new eh9(i, wueVar, context);
    }
}
