// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class eea extends sac {
    static {
        sac.h(new eea());
    }

    public static tac i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        tac K = tac.K(eea.class);
        K.m = str;
        K.n = charSequence;
        K.o = str2;
        K.E = onClickListener;
        K.p = charSequence2;
        K.F = onClickListener2;
        return K;
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        fea feaVar = (fea) view;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        CharSequence charSequence3 = tacVar.o;
        View.OnClickListener onClickListener = tacVar.E;
        CharSequence charSequence4 = tacVar.p;
        View.OnClickListener onClickListener2 = tacVar.F;
        d51 d51Var = feaVar.e;
        s76 s76Var = feaVar.b;
        s76Var.setText(yv3.m(charSequence, s76Var.getPaint().getFontMetricsInt(), false, null, 0));
        s76 s76Var2 = feaVar.c;
        s76Var2.setText(yv3.m(charSequence2, s76Var2.getPaint().getFontMetricsInt(), false, null, 0));
        d51 d51Var2 = feaVar.d;
        d51Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        d51Var2.setText(charSequence3);
        d51Var2.setOnClickListener(onClickListener);
        d51Var.setText(charSequence4);
        d51Var.setOnClickListener(onClickListener2);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new fea(context, kqbVar);
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
