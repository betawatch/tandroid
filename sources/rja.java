// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rja extends rgc {
    static {
        rgc.h(new rja());
    }

    public static sgc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        sgc L = sgc.L(rja.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        sja sjaVar = (sja) view;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        CharSequence charSequence3 = sgcVar.o;
        View.OnClickListener onClickListener = sgcVar.E;
        CharSequence charSequence4 = sgcVar.p;
        View.OnClickListener onClickListener2 = sgcVar.F;
        l61 l61Var = sjaVar.e;
        ic6 ic6Var = sjaVar.b;
        ic6Var.setText(dy3.m(charSequence, ic6Var.getPaint().getFontMetricsInt(), false, null, 0));
        ic6 ic6Var2 = sjaVar.c;
        ic6Var2.setText(dy3.m(charSequence2, ic6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        l61 l61Var2 = sjaVar.d;
        l61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        l61Var2.setText(charSequence3);
        l61Var2.setOnClickListener(onClickListener);
        l61Var.setText(charSequence4);
        l61Var.setOnClickListener(onClickListener2);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new sja(context, iwbVar);
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}
