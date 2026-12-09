// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hcc extends rgc {
    static {
        rgc.h(new hcc());
    }

    public static sgc i(int i, String str, String str2, String str3, fcc fccVar) {
        return j(i, str, str2, str3, fccVar, false, null, null);
    }

    public static sgc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        sgc L = sgc.L(hcc.class);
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

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        icc iccVar = (icc) view;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        CharSequence charSequence3 = sgcVar.o;
        View.OnClickListener onClickListener = sgcVar.E;
        boolean z2 = sgcVar.e;
        View.OnClickListener onClickListener2 = sgcVar.F;
        Object obj = sgcVar.H;
        iccVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return TextUtils.equals(sgcVar.m, sgcVar2.m) && TextUtils.equals(sgcVar.n, sgcVar2.n) && TextUtils.equals(sgcVar.o, sgcVar2.o) && sgcVar.F == sgcVar2.F;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new icc(context, iwbVar);
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d;
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}
