// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class udc extends yhc {
    static {
        yhc.h(new udc());
    }

    public static zhc i(int i, String str, String str2, String str3, sdc sdcVar) {
        return j(i, str, str2, str3, sdcVar, false, null, null);
    }

    public static zhc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        zhc M = zhc.M(udc.class);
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

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        vdc vdcVar = (vdc) view;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        CharSequence charSequence3 = zhcVar.o;
        View.OnClickListener onClickListener = zhcVar.E;
        boolean z2 = zhcVar.e;
        View.OnClickListener onClickListener2 = zhcVar.F;
        Object obj = zhcVar.H;
        vdcVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return TextUtils.equals(zhcVar.m, zhcVar2.m) && TextUtils.equals(zhcVar.n, zhcVar2.n) && TextUtils.equals(zhcVar.o, zhcVar2.o) && zhcVar.F == zhcVar2.F;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new vdc(context, rxbVar);
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d;
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}
