// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uka extends yhc {
    static {
        yhc.h(new uka());
    }

    public static zhc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        zhc M = zhc.M(uka.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        vka vkaVar = (vka) view;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        CharSequence charSequence3 = zhcVar.o;
        View.OnClickListener onClickListener = zhcVar.E;
        CharSequence charSequence4 = zhcVar.p;
        View.OnClickListener onClickListener2 = zhcVar.F;
        o61 o61Var = vkaVar.e;
        dd6 dd6Var = vkaVar.b;
        dd6Var.setText(oy3.m(charSequence, dd6Var.getPaint().getFontMetricsInt(), false, null, 0));
        dd6 dd6Var2 = vkaVar.c;
        dd6Var2.setText(oy3.m(charSequence2, dd6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        o61 o61Var2 = vkaVar.d;
        o61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        o61Var2.setText(charSequence3);
        o61Var2.setOnClickListener(onClickListener);
        o61Var.setText(charSequence4);
        o61Var.setOnClickListener(onClickListener2);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new vka(context, rxbVar);
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}
