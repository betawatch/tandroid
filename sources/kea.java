// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kea extends dbc {
    static {
        dbc.h(new kea());
    }

    public static ebc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        ebc K = ebc.K(kea.class);
        K.m = str;
        K.n = charSequence;
        K.o = str2;
        K.E = onClickListener;
        K.p = charSequence2;
        K.F = onClickListener2;
        return K;
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        lea leaVar = (lea) view;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        CharSequence charSequence3 = ebcVar.o;
        View.OnClickListener onClickListener = ebcVar.E;
        CharSequence charSequence4 = ebcVar.p;
        View.OnClickListener onClickListener2 = ebcVar.F;
        c61 c61Var = leaVar.e;
        n86 n86Var = leaVar.b;
        n86Var.setText(uw3.m(charSequence, n86Var.getPaint().getFontMetricsInt(), false, null, 0));
        n86 n86Var2 = leaVar.c;
        n86Var2.setText(uw3.m(charSequence2, n86Var2.getPaint().getFontMetricsInt(), false, null, 0));
        c61 c61Var2 = leaVar.d;
        c61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        c61Var2.setText(charSequence3);
        c61Var2.setOnClickListener(onClickListener);
        c61Var.setText(charSequence4);
        c61Var.setOnClickListener(onClickListener2);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new lea(context, wqbVar);
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
