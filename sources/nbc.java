// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nbc extends xfc {
    static {
        xfc.h(new nbc());
    }

    public static yfc i(int i, String str, String str2, String str3, lbc lbcVar) {
        return j(i, str, str2, str3, lbcVar, false, null, null);
    }

    public static yfc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        yfc L = yfc.L(nbc.class);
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

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        obc obcVar = (obc) view;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        CharSequence charSequence3 = yfcVar.o;
        View.OnClickListener onClickListener = yfcVar.E;
        boolean z2 = yfcVar.e;
        View.OnClickListener onClickListener2 = yfcVar.F;
        Object obj = yfcVar.H;
        obcVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return TextUtils.equals(yfcVar.m, yfcVar2.m) && TextUtils.equals(yfcVar.n, yfcVar2.n) && TextUtils.equals(yfcVar.o, yfcVar2.o) && yfcVar.F == yfcVar2.F;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new obc(context, nvbVar);
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d;
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
