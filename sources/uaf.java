// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uaf extends yef {
    static {
        yef.h(new uaf());
    }

    public static zef i(int i, String str, String str2, String str3, saf safVar) {
        return j(i, str, str2, str3, safVar, false, null, null);
    }

    public static zef j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, a0 a0Var) {
        zef M = zef.M(uaf.class);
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

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        vaf vafVar = (vaf) view;
        CharSequence charSequence = zefVar.m;
        CharSequence charSequence2 = zefVar.n;
        CharSequence charSequence3 = zefVar.o;
        View.OnClickListener onClickListener = zefVar.E;
        boolean z2 = zefVar.e;
        View.OnClickListener onClickListener2 = zefVar.F;
        Object obj = zefVar.H;
        vafVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return TextUtils.equals(zefVar.m, zefVar2.m) && TextUtils.equals(zefVar.n, zefVar2.n) && TextUtils.equals(zefVar.o, zefVar2.o) && zefVar.F == zefVar2.F;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new vaf(context, aveVar);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d;
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
