// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bec extends fic {
    static {
        fic.h(new bec());
    }

    public static gic i(int i, String str, String str2, String str3, zdc zdcVar) {
        return j(i, str, str2, str3, zdcVar, false, null, null);
    }

    public static gic j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        gic M = gic.M(bec.class);
        M.d = i;
        M.m = str;
        M.n = str2;
        M.o = str3;
        M.E = onClickListener;
        M.e = z;
        M.F = onClickListener2;
        M.H = b0Var;
        return M;
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        cec cecVar = (cec) view;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        CharSequence charSequence3 = gicVar.o;
        View.OnClickListener onClickListener = gicVar.E;
        boolean z2 = gicVar.e;
        View.OnClickListener onClickListener2 = gicVar.F;
        Object obj = gicVar.H;
        cecVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return TextUtils.equals(gicVar.m, gicVar2.m) && TextUtils.equals(gicVar.n, gicVar2.n) && TextUtils.equals(gicVar.o, gicVar2.o) && gicVar.F == gicVar2.F;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new cec(context, yxbVar);
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d;
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}
