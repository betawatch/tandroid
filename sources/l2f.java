// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l2f extends u6f {
    static {
        u6f.h(new l2f());
    }

    public static v6f i(int i, String str, String str2, String str3, j2f j2fVar) {
        return j(i, str, str2, str3, j2fVar, false, null, null);
    }

    public static v6f j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, a0 a0Var) {
        v6f M = v6f.M(l2f.class);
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

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        m2f m2fVar = (m2f) view;
        CharSequence charSequence = v6fVar.m;
        CharSequence charSequence2 = v6fVar.n;
        CharSequence charSequence3 = v6fVar.o;
        View.OnClickListener onClickListener = v6fVar.E;
        boolean z2 = v6fVar.e;
        View.OnClickListener onClickListener2 = v6fVar.F;
        Object obj = v6fVar.H;
        m2fVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return TextUtils.equals(v6fVar.m, v6fVar2.m) && TextUtils.equals(v6fVar.n, v6fVar2.n) && TextUtils.equals(v6fVar.o, v6fVar2.o) && v6fVar.F == v6fVar2.F;
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new m2f(context, uleVar);
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d;
    }

    @Override // u6f
    public final boolean f() {
        return false;
    }
}
