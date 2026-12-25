// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class snc extends xrc {
    static {
        xrc.h(new snc());
    }

    public static yrc i(int i, String str, String str2, String str3, qnc qncVar) {
        return j(i, str, str2, str3, qncVar, false, null, null);
    }

    public static yrc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, a0 a0Var) {
        yrc M = yrc.M(snc.class);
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

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        tnc tncVar = (tnc) view;
        CharSequence charSequence = yrcVar.m;
        CharSequence charSequence2 = yrcVar.n;
        CharSequence charSequence3 = yrcVar.o;
        View.OnClickListener onClickListener = yrcVar.E;
        boolean z2 = yrcVar.e;
        View.OnClickListener onClickListener2 = yrcVar.F;
        Object obj = yrcVar.H;
        tncVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return TextUtils.equals(yrcVar.m, yrcVar2.m) && TextUtils.equals(yrcVar.n, yrcVar2.n) && TextUtils.equals(yrcVar.o, yrcVar2.o) && yrcVar.F == yrcVar2.F;
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new tnc(context, z6cVar);
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.d == yrcVar2.d;
    }

    @Override // xrc
    public final boolean f() {
        return false;
    }
}
