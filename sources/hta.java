// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hta extends yae {
    static {
        yae.h(new hta());
    }

    public static zae i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        zae M = zae.M(hta.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ita itaVar = (ita) view;
        CharSequence charSequence = zaeVar.m;
        CharSequence charSequence2 = zaeVar.n;
        CharSequence charSequence3 = zaeVar.o;
        View.OnClickListener onClickListener = zaeVar.E;
        CharSequence charSequence4 = zaeVar.p;
        View.OnClickListener onClickListener2 = zaeVar.F;
        y71 y71Var = itaVar.e;
        nj6 nj6Var = itaVar.b;
        nj6Var.setText(o24.m(charSequence, nj6Var.getPaint().getFontMetricsInt(), false, null, 0));
        nj6 nj6Var2 = itaVar.c;
        nj6Var2.setText(o24.m(charSequence2, nj6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        y71 y71Var2 = itaVar.d;
        y71Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        y71Var2.setText(charSequence3);
        y71Var2.setOnClickListener(onClickListener);
        y71Var.setText(charSequence4);
        y71Var.setOnClickListener(onClickListener2);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new ita(context, bqdVar);
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
