// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bcc extends fgc {
    static {
        fgc.h(new bcc());
    }

    public static ggc i(int i, String str, String str2, String str3, zbc zbcVar) {
        return j(i, str, str2, str3, zbcVar, false, null, null);
    }

    public static ggc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        ggc L = ggc.L(bcc.class);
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

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ccc cccVar = (ccc) view;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        CharSequence charSequence3 = ggcVar.o;
        View.OnClickListener onClickListener = ggcVar.E;
        boolean z2 = ggcVar.e;
        View.OnClickListener onClickListener2 = ggcVar.F;
        Object obj = ggcVar.H;
        cccVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return TextUtils.equals(ggcVar.m, ggcVar2.m) && TextUtils.equals(ggcVar.n, ggcVar2.n) && TextUtils.equals(ggcVar.o, ggcVar2.o) && ggcVar.F == ggcVar2.F;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new ccc(context, ewbVar);
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d;
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
