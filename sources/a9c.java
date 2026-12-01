// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class a9c extends gdc {
    static {
        gdc.h(new a9c());
    }

    public static hdc i(int i, String str, String str2, String str3, y8c y8cVar) {
        return j(i, str, str2, str3, y8cVar, false, null, null);
    }

    public static hdc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        hdc L = hdc.L(a9c.class);
        L.d = i;
        L.m = str;
        L.n = str2;
        L.o = str3;
        L.E = onClickListener;
        L.e = z;
        L.F = onClickListener2;
        L.H = b0Var;
        return L;
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        b9c b9cVar = (b9c) view;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        CharSequence charSequence3 = hdcVar.o;
        View.OnClickListener onClickListener = hdcVar.E;
        boolean z2 = hdcVar.e;
        View.OnClickListener onClickListener2 = hdcVar.F;
        Object obj = hdcVar.H;
        View.OnClickListener onClickListener3 = obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null;
        LinearLayout linearLayout = b9cVar.r;
        LinearLayout linearLayout2 = b9cVar.h;
        LinearLayout linearLayout3 = b9cVar.b;
        b9cVar.c.setText(charSequence);
        b9cVar.d.setText(charSequence2);
        b9cVar.e.setText(charSequence3);
        b9cVar.f.setVisibility(onClickListener != null ? 0 : 8);
        linearLayout3.setOnClickListener(onClickListener);
        linearLayout3.setClickable(onClickListener != null);
        b9cVar.n.a(z2, false);
        linearLayout2.setVisibility(onClickListener2 != null ? 0 : 8);
        linearLayout2.setOnClickListener(onClickListener2);
        linearLayout.setVisibility(onClickListener3 != null ? 0 : 8);
        linearLayout.setOnClickListener(new hnb(b9cVar, onClickListener3, (byte) 6));
        b9cVar.updateColors();
    }

    @Override // gdc
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        return TextUtils.equals(hdcVar.m, hdcVar2.m) && TextUtils.equals(hdcVar.n, hdcVar2.n) && TextUtils.equals(hdcVar.o, hdcVar2.o) && hdcVar.F == hdcVar2.F;
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new b9c(context, atbVar);
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d;
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
