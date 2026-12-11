// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kja extends fgc {
    static {
        fgc.h(new kja());
    }

    public static ggc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        ggc L = ggc.L(kja.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        lja ljaVar = (lja) view;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        CharSequence charSequence3 = ggcVar.o;
        View.OnClickListener onClickListener = ggcVar.E;
        CharSequence charSequence4 = ggcVar.p;
        View.OnClickListener onClickListener2 = ggcVar.F;
        l61 l61Var = ljaVar.e;
        hc6 hc6Var = ljaVar.b;
        hc6Var.setText(ay3.m(charSequence, hc6Var.getPaint().getFontMetricsInt(), false, null, 0));
        hc6 hc6Var2 = ljaVar.c;
        hc6Var2.setText(ay3.m(charSequence2, hc6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        l61 l61Var2 = ljaVar.d;
        l61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        l61Var2.setText(charSequence3);
        l61Var2.setOnClickListener(onClickListener);
        l61Var.setText(charSequence4);
        l61Var.setOnClickListener(onClickListener2);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new lja(context, ewbVar);
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
