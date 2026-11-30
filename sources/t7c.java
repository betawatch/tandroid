// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t7c extends zbc {
    static {
        zbc.h(new t7c());
    }

    public static acc i(int i, String str, String str2, String str3, r7c r7cVar) {
        return j(i, str, str2, str3, r7cVar, false, null, null);
    }

    public static acc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        acc K = acc.K(t7c.class);
        K.d = i;
        K.m = str;
        K.n = str2;
        K.o = str3;
        K.E = onClickListener;
        K.e = z;
        K.F = onClickListener2;
        K.H = b0Var;
        return K;
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        u7c u7cVar = (u7c) view;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        CharSequence charSequence3 = accVar.o;
        View.OnClickListener onClickListener = accVar.E;
        boolean z2 = accVar.e;
        View.OnClickListener onClickListener2 = accVar.F;
        Object obj = accVar.H;
        View.OnClickListener onClickListener3 = obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null;
        LinearLayout linearLayout = u7cVar.r;
        LinearLayout linearLayout2 = u7cVar.h;
        LinearLayout linearLayout3 = u7cVar.b;
        u7cVar.c.setText(charSequence);
        u7cVar.d.setText(charSequence2);
        u7cVar.e.setText(charSequence3);
        u7cVar.f.setVisibility(onClickListener != null ? 0 : 8);
        linearLayout3.setOnClickListener(onClickListener);
        linearLayout3.setClickable(onClickListener != null);
        u7cVar.n.a(z2, false);
        linearLayout2.setVisibility(onClickListener2 != null ? 0 : 8);
        linearLayout2.setOnClickListener(onClickListener2);
        linearLayout.setVisibility(onClickListener3 != null ? 0 : 8);
        linearLayout.setOnClickListener(new anb(u7cVar, onClickListener3, (byte) 5));
        u7cVar.updateColors();
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        return TextUtils.equals(accVar.m, accVar2.m) && TextUtils.equals(accVar.n, accVar2.n) && TextUtils.equals(accVar.o, accVar2.o) && accVar.F == accVar2.F;
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new u7c(context, trbVar);
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d;
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
