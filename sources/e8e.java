// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e8e extends kce {
    static {
        kce.h(new e8e());
    }

    public static lce i(int i, String str, String str2, String str3, c8e c8eVar) {
        return j(i, str, str2, str3, c8eVar, false, null, null);
    }

    public static lce j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, a0 a0Var) {
        lce M = lce.M(e8e.class);
        M.d = i;
        M.m = str;
        M.n = str2;
        M.o = str3;
        M.E = onClickListener;
        M.e = z;
        M.F = onClickListener2;
        M.H = a0Var;
        return M;
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        f8e f8eVar = (f8e) view;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        CharSequence charSequence3 = lceVar.o;
        View.OnClickListener onClickListener = lceVar.E;
        boolean z2 = lceVar.e;
        View.OnClickListener onClickListener2 = lceVar.F;
        Object obj = lceVar.H;
        f8eVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return TextUtils.equals(lceVar.m, lceVar2.m) && TextUtils.equals(lceVar.n, lceVar2.n) && TextUtils.equals(lceVar.o, lceVar2.o) && lceVar.F == lceVar2.F;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new f8e(context, krdVar);
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d;
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
