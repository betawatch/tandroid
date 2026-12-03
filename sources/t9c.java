// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class t9c extends bec {
    static {
        bec.h(new t9c());
    }

    public static cec i(int i, String str, String str2, String str3, r9c r9cVar) {
        return j(i, str, str2, str3, r9cVar, false, null, null);
    }

    public static cec j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        cec L = cec.L(t9c.class);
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

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        u9c u9cVar = (u9c) view;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        CharSequence charSequence3 = cecVar.o;
        View.OnClickListener onClickListener = cecVar.E;
        boolean z2 = cecVar.e;
        View.OnClickListener onClickListener2 = cecVar.F;
        Object obj = cecVar.H;
        View.OnClickListener onClickListener3 = obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null;
        LinearLayout linearLayout = u9cVar.r;
        LinearLayout linearLayout2 = u9cVar.h;
        LinearLayout linearLayout3 = u9cVar.b;
        u9cVar.c.setText(charSequence);
        u9cVar.d.setText(charSequence2);
        u9cVar.e.setText(charSequence3);
        u9cVar.f.setVisibility(onClickListener != null ? 0 : 8);
        linearLayout3.setOnClickListener(onClickListener);
        linearLayout3.setClickable(onClickListener != null);
        u9cVar.n.a(z2, false);
        linearLayout2.setVisibility(onClickListener2 != null ? 0 : 8);
        linearLayout2.setOnClickListener(onClickListener2);
        linearLayout.setVisibility(onClickListener3 != null ? 0 : 8);
        linearLayout.setOnClickListener(new aob(u9cVar, onClickListener3, (byte) 6));
        u9cVar.updateColors();
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return TextUtils.equals(cecVar.m, cecVar2.m) && TextUtils.equals(cecVar.n, cecVar2.n) && TextUtils.equals(cecVar.o, cecVar2.o) && cecVar.F == cecVar2.F;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new u9c(context, stbVar);
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
