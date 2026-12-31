// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gh9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new gh9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        hh9 hh9Var = (hh9) view;
        zwc zwcVar = (zwc) affVar.H;
        int i = affVar.A;
        String str = (String) affVar.m;
        boolean z2 = affVar.e;
        wue wueVar = hh9Var.S;
        d79 d79Var = hh9Var.c;
        fh9 fh9Var = hh9Var.g0;
        if (fh9Var == null || hh9Var.f0 != zwcVar.document.id) {
            hh9Var.f0 = zwcVar.document.id;
            if (fh9Var != null) {
                fh9Var.o(d79Var);
            }
            fh9 fh9Var2 = new fh9(3, hh9Var.e0, zwcVar.document);
            hh9Var.g0 = fh9Var2;
            bwe.x(hh9Var, fh9Var2, ave.y8, wueVar, PorterDuff.Mode.SRC_IN);
        }
        if (d79Var.isAttachedToWindow()) {
            hh9Var.g0.b(d79Var);
        }
        CharSequence charSequence = zwcVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = pm.y1(charSequence, str, wueVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new xef(pm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        hh9Var.k(charSequence, 0, hh9Var.g0);
        hh9Var.setChecked(z2);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new hh9(i, wueVar, context);
    }
}
