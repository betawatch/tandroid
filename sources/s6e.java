// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s6e extends yae {
    static {
        yae.h(new s6e());
    }

    public static zae i(int i, String str, String str2, String str3, q6e q6eVar) {
        return j(i, str, str2, str3, q6eVar, false, null, null);
    }

    public static zae j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, a0 a0Var) {
        zae M = zae.M(s6e.class);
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

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        t6e t6eVar = (t6e) view;
        CharSequence charSequence = zaeVar.m;
        CharSequence charSequence2 = zaeVar.n;
        CharSequence charSequence3 = zaeVar.o;
        View.OnClickListener onClickListener = zaeVar.E;
        boolean z2 = zaeVar.e;
        View.OnClickListener onClickListener2 = zaeVar.F;
        Object obj = zaeVar.H;
        t6eVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return TextUtils.equals(zaeVar.m, zaeVar2.m) && TextUtils.equals(zaeVar.n, zaeVar2.n) && TextUtils.equals(zaeVar.o, zaeVar2.o) && zaeVar.F == zaeVar2.F;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new t6e(context, bqdVar);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d;
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
