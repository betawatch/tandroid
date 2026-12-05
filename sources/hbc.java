// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hbc extends qfc {
    static {
        qfc.h(new hbc());
    }

    public static rfc i(int i, String str, String str2, String str3, fbc fbcVar) {
        return j(i, str, str2, str3, fbcVar, false, null, null);
    }

    public static rfc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        rfc L = rfc.L(hbc.class);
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

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ibc ibcVar = (ibc) view;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        CharSequence charSequence3 = rfcVar.o;
        View.OnClickListener onClickListener = rfcVar.E;
        boolean z2 = rfcVar.e;
        View.OnClickListener onClickListener2 = rfcVar.F;
        Object obj = rfcVar.H;
        ibcVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return TextUtils.equals(rfcVar.m, rfcVar2.m) && TextUtils.equals(rfcVar.n, rfcVar2.n) && TextUtils.equals(rfcVar.o, rfcVar2.o) && rfcVar.F == rfcVar2.F;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new ibc(context, hvbVar);
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d;
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
