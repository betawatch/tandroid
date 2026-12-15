// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fec extends jic {
    static {
        jic.h(new fec());
    }

    public static kic i(int i, String str, String str2, String str3, dec decVar) {
        return j(i, str, str2, str3, decVar, false, null, null);
    }

    public static kic j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        kic M = kic.M(fec.class);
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

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        gec gecVar = (gec) view;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        CharSequence charSequence3 = kicVar.o;
        View.OnClickListener onClickListener = kicVar.E;
        boolean z2 = kicVar.e;
        View.OnClickListener onClickListener2 = kicVar.F;
        Object obj = kicVar.H;
        gecVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return TextUtils.equals(kicVar.m, kicVar2.m) && TextUtils.equals(kicVar.n, kicVar2.n) && TextUtils.equals(kicVar.o, kicVar2.o) && kicVar.F == kicVar2.F;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new gec(context, cybVar);
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.d == kicVar2.d;
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}
