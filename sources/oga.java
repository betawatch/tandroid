// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class oga extends edc {
    static {
        edc.h(new oga());
    }

    public static fdc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        fdc L = fdc.L(oga.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        pga pgaVar = (pga) view;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        CharSequence charSequence3 = fdcVar.o;
        View.OnClickListener onClickListener = fdcVar.E;
        CharSequence charSequence4 = fdcVar.p;
        View.OnClickListener onClickListener2 = fdcVar.F;
        o51 o51Var = pgaVar.e;
        t96 t96Var = pgaVar.b;
        t96Var.setText(zw3.m(charSequence, t96Var.getPaint().getFontMetricsInt(), false, null, 0));
        t96 t96Var2 = pgaVar.c;
        t96Var2.setText(zw3.m(charSequence2, t96Var2.getPaint().getFontMetricsInt(), false, null, 0));
        o51 o51Var2 = pgaVar.d;
        o51Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        o51Var2.setText(charSequence3);
        o51Var2.setOnClickListener(onClickListener);
        o51Var.setText(charSequence4);
        o51Var.setOnClickListener(onClickListener2);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new pga(context, ysbVar);
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
