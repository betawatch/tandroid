// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dha extends aec {
    static {
        aec.h(new dha());
    }

    public static bec i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        bec L = bec.L(dha.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        eha ehaVar = (eha) view;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        CharSequence charSequence3 = becVar.o;
        View.OnClickListener onClickListener = becVar.E;
        CharSequence charSequence4 = becVar.p;
        View.OnClickListener onClickListener2 = becVar.F;
        a61 a61Var = ehaVar.e;
        ma6 ma6Var = ehaVar.b;
        ma6Var.setText(sx3.m(charSequence, ma6Var.getPaint().getFontMetricsInt(), false, null, 0));
        ma6 ma6Var2 = ehaVar.c;
        ma6Var2.setText(sx3.m(charSequence2, ma6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        a61 a61Var2 = ehaVar.d;
        a61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        a61Var2.setText(charSequence3);
        a61Var2.setOnClickListener(onClickListener);
        a61Var.setText(charSequence4);
        a61Var.setOnClickListener(onClickListener2);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new eha(context, rtbVar);
    }

    @Override // aec
    public final boolean f() {
        return false;
    }
}
