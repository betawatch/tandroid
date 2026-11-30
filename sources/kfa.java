// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kfa extends zbc {
    static {
        zbc.h(new kfa());
    }

    public static acc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        acc K = acc.K(kfa.class);
        K.m = str;
        K.n = charSequence;
        K.o = str2;
        K.E = onClickListener;
        K.p = charSequence2;
        K.F = onClickListener2;
        return K;
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        lfa lfaVar = (lfa) view;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        CharSequence charSequence3 = accVar.o;
        View.OnClickListener onClickListener = accVar.E;
        CharSequence charSequence4 = accVar.p;
        View.OnClickListener onClickListener2 = accVar.F;
        d51 d51Var = lfaVar.e;
        v86 v86Var = lfaVar.b;
        v86Var.setText(bw3.m(charSequence, v86Var.getPaint().getFontMetricsInt(), false, null, 0));
        v86 v86Var2 = lfaVar.c;
        v86Var2.setText(bw3.m(charSequence2, v86Var2.getPaint().getFontMetricsInt(), false, null, 0));
        d51 d51Var2 = lfaVar.d;
        d51Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        d51Var2.setText(charSequence3);
        d51Var2.setOnClickListener(onClickListener);
        d51Var.setText(charSequence4);
        d51Var.setOnClickListener(onClickListener2);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new lfa(context, trbVar);
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
