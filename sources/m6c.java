// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m6c extends sac {
    static {
        sac.h(new m6c());
    }

    public static tac i(int i, String str, String str2, String str3, k6c k6cVar) {
        return j(i, str, str2, str3, k6cVar, false, null, null);
    }

    public static tac j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        tac K = tac.K(m6c.class);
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

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        n6c n6cVar = (n6c) view;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        CharSequence charSequence3 = tacVar.o;
        View.OnClickListener onClickListener = tacVar.E;
        boolean z2 = tacVar.e;
        View.OnClickListener onClickListener2 = tacVar.F;
        Object obj = tacVar.H;
        View.OnClickListener onClickListener3 = obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null;
        LinearLayout linearLayout = n6cVar.r;
        LinearLayout linearLayout2 = n6cVar.h;
        LinearLayout linearLayout3 = n6cVar.b;
        n6cVar.c.setText(charSequence);
        n6cVar.d.setText(charSequence2);
        n6cVar.e.setText(charSequence3);
        n6cVar.f.setVisibility(onClickListener != null ? 0 : 8);
        linearLayout3.setOnClickListener(onClickListener);
        linearLayout3.setClickable(onClickListener != null);
        n6cVar.n.a(z2, false);
        linearLayout2.setVisibility(onClickListener2 != null ? 0 : 8);
        linearLayout2.setOnClickListener(onClickListener2);
        linearLayout.setVisibility(onClickListener3 != null ? 0 : 8);
        linearLayout.setOnClickListener(new slb(n6cVar, onClickListener3, (byte) 5));
        n6cVar.updateColors();
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        return TextUtils.equals(tacVar.m, tacVar2.m) && TextUtils.equals(tacVar.n, tacVar2.n) && TextUtils.equals(tacVar.o, tacVar2.o) && tacVar.F == tacVar2.F;
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new n6c(context, kqbVar);
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d;
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
