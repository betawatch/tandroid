// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ala extends jic {
    static {
        jic.h(new ala());
    }

    public static kic i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        kic M = kic.M(ala.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        bla blaVar = (bla) view;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        CharSequence charSequence3 = kicVar.o;
        View.OnClickListener onClickListener = kicVar.E;
        CharSequence charSequence4 = kicVar.p;
        View.OnClickListener onClickListener2 = kicVar.F;
        o61 o61Var = blaVar.e;
        id6 id6Var = blaVar.b;
        id6Var.setText(ry3.m(charSequence, id6Var.getPaint().getFontMetricsInt(), false, null, 0));
        id6 id6Var2 = blaVar.c;
        id6Var2.setText(ry3.m(charSequence2, id6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        o61 o61Var2 = blaVar.d;
        o61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        o61Var2.setText(charSequence3);
        o61Var2.setOnClickListener(onClickListener);
        o61Var.setText(charSequence4);
        o61Var.setOnClickListener(onClickListener2);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new bla(context, cybVar);
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}
