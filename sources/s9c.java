// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s9c extends aec {
    static {
        aec.h(new s9c());
    }

    public static bec i(int i, String str, String str2, String str3, q9c q9cVar) {
        return j(i, str, str2, str3, q9cVar, false, null, null);
    }

    public static bec j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        bec L = bec.L(s9c.class);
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

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        t9c t9cVar = (t9c) view;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        CharSequence charSequence3 = becVar.o;
        View.OnClickListener onClickListener = becVar.E;
        boolean z2 = becVar.e;
        View.OnClickListener onClickListener2 = becVar.F;
        Object obj = becVar.H;
        View.OnClickListener onClickListener3 = obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null;
        LinearLayout linearLayout = t9cVar.r;
        LinearLayout linearLayout2 = t9cVar.h;
        LinearLayout linearLayout3 = t9cVar.b;
        t9cVar.c.setText(charSequence);
        t9cVar.d.setText(charSequence2);
        t9cVar.e.setText(charSequence3);
        t9cVar.f.setVisibility(onClickListener != null ? 0 : 8);
        linearLayout3.setOnClickListener(onClickListener);
        linearLayout3.setClickable(onClickListener != null);
        t9cVar.n.a(z2, false);
        linearLayout2.setVisibility(onClickListener2 != null ? 0 : 8);
        linearLayout2.setOnClickListener(onClickListener2);
        linearLayout.setVisibility(onClickListener3 != null ? 0 : 8);
        linearLayout.setOnClickListener(new znb(t9cVar, onClickListener3, (byte) 6));
        t9cVar.updateColors();
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return TextUtils.equals(becVar.m, becVar2.m) && TextUtils.equals(becVar.n, becVar2.n) && TextUtils.equals(becVar.o, becVar2.o) && becVar.F == becVar2.F;
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new t9c(context, rtbVar);
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d;
    }

    @Override // aec
    public final boolean f() {
        return false;
    }
}
