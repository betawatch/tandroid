// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lia extends qfc {
    static {
        qfc.h(new lia());
    }

    public static rfc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        rfc L = rfc.L(lia.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        mia miaVar = (mia) view;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        CharSequence charSequence3 = rfcVar.o;
        View.OnClickListener onClickListener = rfcVar.E;
        CharSequence charSequence4 = rfcVar.p;
        View.OnClickListener onClickListener2 = rfcVar.F;
        b61 b61Var = miaVar.e;
        ya6 ya6Var = miaVar.b;
        ya6Var.setText(ux3.m(charSequence, ya6Var.getPaint().getFontMetricsInt(), false, null, 0));
        ya6 ya6Var2 = miaVar.c;
        ya6Var2.setText(ux3.m(charSequence2, ya6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        b61 b61Var2 = miaVar.d;
        b61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        b61Var2.setText(charSequence3);
        b61Var2.setOnClickListener(onClickListener);
        b61Var.setText(charSequence4);
        b61Var.setOnClickListener(onClickListener2);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new mia(context, hvbVar);
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
