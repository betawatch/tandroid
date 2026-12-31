// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hfa extends zef {
    static {
        zef.h(new hfa());
    }

    public static aff i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        aff M = aff.M(hfa.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ifa ifaVar = (ifa) view;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        CharSequence charSequence3 = affVar.o;
        View.OnClickListener onClickListener = affVar.E;
        CharSequence charSequence4 = affVar.p;
        View.OnClickListener onClickListener2 = affVar.F;
        k61 k61Var = ifaVar.e;
        aa6 aa6Var = ifaVar.b;
        aa6Var.setText(wx3.m(charSequence, aa6Var.getPaint().getFontMetricsInt(), false, null, 0));
        aa6 aa6Var2 = ifaVar.c;
        aa6Var2.setText(wx3.m(charSequence2, aa6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        k61 k61Var2 = ifaVar.d;
        k61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        k61Var2.setText(charSequence3);
        k61Var2.setOnClickListener(onClickListener);
        k61Var.setText(charSequence4);
        k61Var.setOnClickListener(onClickListener2);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ifa(context, wueVar);
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
